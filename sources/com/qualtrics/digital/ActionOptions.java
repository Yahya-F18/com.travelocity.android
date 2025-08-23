package com.qualtrics.digital;

import com.expedia.p125lx.common.MapConstants;

/* compiled from: InterceptJsonClasses.java */
/* loaded from: classes11.dex */
class ActionOptions {
    private String actionSetSampleRate;

    public Double getActionSetSampleRate() {
        String str = this.actionSetSampleRate;
        return str == null ? Double.valueOf(MapConstants.DEFAULT_COORDINATE) : Double.valueOf(Double.parseDouble(str));
    }
}
