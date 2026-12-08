/*
 * Copyright (C) 2005 - Sapio Sciences <support@sapiosciences.com>
 * ====================================================================
 * This software is the property of Sapio Sciences.
 * ====================================================================
 */
package com.velox.buttons.FormToolbarButtons;

import com.velox.RemoteIconUtil;
import com.velox.api.plugin.PluginResult;
import com.velox.api.plugin.invocation.context.FormToolbarContext;
import com.velox.api.plugin.invocation.context.OnFormToolbarContext;
import com.velox.managers.PKSampleAnalysisReportGenerator;
import com.velox.recordmodels.StudyModel;
import com.velox.sapio.commons.exemplar.plugin.veloxplugin.DefaultFormToolbarPlugin;

/**
 * Study form button that generates the PK Sample Analysis Report with the client signature page (B2S1-269).
 * Same report as the standard button; only the template differs. Built by PKSampleAnalysisReportGenerator.
 */
public class GeneratePkSampleAnalysisReportClientSignature extends DefaultFormToolbarPlugin {

    /** The standard template plus the client signature page. */
    private static final String TEMPLATE_NAME = "PK Sample Analysis Report Plus Signatures";

    @Override
    public String getLine1Text() {
        return "PK Analysis Report";
    }

    @Override
    public String getLine2Text() {
        return "(Client Signature)";
    }

    @Override
    public String getDescription() {
        return "Generate the PK sample analysis report with the client signature page.";
    }

    @Override
    public byte[] getIcon() {
        return RemoteIconUtil.getRemoteIcon(this, "card-text-outline.svg");
    }

    @Override
    public boolean onFormToolbar(OnFormToolbarContext ctx) throws Throwable {
        return StudyModel.DATA_TYPE_NAME.equals(ctx.getDataTypeName())
                && PKSampleAnalysisReportGenerator.isAllowedGroup(user);
    }

    @Override
    protected PluginResult run(FormToolbarContext ctx) throws Throwable {
        StudyModel study = instMan.addExistingRecordOfType(ctx.getDataRecord(), StudyModel.class);
        PKSampleAnalysisReportGenerator generator =
                new PKSampleAnalysisReportGenerator(exemplarContext, dataRecordManager, clientCallback);
        return new PluginResult(generator.generate(study, TEMPLATE_NAME));
    }
}
