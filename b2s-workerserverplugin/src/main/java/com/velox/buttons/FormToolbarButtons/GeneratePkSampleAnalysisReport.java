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
 * Study form button that generates the standard PK Sample Analysis Report, with no client signature page
 * (B2S1-136, B2S1-269 AC 2). The report itself is built by PKSampleAnalysisReportGenerator.
 */
public class GeneratePkSampleAnalysisReport extends DefaultFormToolbarPlugin {

    private static final String TEMPLATE_NAME = "B2S_PK_SampleAnalysisReport";

    @Override
    public String getLine1Text() {
        return "PK Analysis";
    }

    @Override
    public String getLine2Text() {
        return "Report";
    }

    @Override
    public String getDescription() {
        return "Generate the PK sample analysis report.";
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
