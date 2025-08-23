package com.expedia.util;

import kotlin.Metadata;

/* compiled from: AppInitializerChecker.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/util/AppInitializerChecker;", "", "<init>", "()V", "initialized", "", "checkAndSet", "set", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AppInitializerChecker {
    public static final int $stable = 8;
    private boolean initialized;

    public final boolean checkAndSet() {
        boolean z14 = this.initialized;
        if (z14) {
            return z14;
        }
        this.initialized = true;
        return false;
    }

    public final void set() {
        this.initialized = true;
    }
}
