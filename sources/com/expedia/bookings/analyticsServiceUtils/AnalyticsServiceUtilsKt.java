package com.expedia.bookings.analyticsServiceUtils;

import kotlin.Metadata;
import kotlin.Result;
import xv3.InterfaceC84098n;

/* compiled from: AnalyticsServiceUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"T", "Lxv3/n;", "resumeWith", "", "resumeIfActive", "(Lxv3/n;Ljava/lang/Object;)V", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AnalyticsServiceUtilsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void resumeIfActive(InterfaceC84098n<? super T> interfaceC84098n, T t14) {
        if (interfaceC84098n.mo106808a()) {
            interfaceC84098n.resumeWith(Result.m122974b(t14));
        }
    }
}
