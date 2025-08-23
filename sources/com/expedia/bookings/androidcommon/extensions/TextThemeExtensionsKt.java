package com.expedia.bookings.androidcommon.extensions;

import kotlin.Metadata;
import md0.sn3;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextThemeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lmd0/sn3;", "Lmd3/c;", "getEGDSTextTheme", "(Lmd0/sn3;)Lmd3/c;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TextThemeExtensionsKt {

    /* compiled from: TextThemeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[sn3.values().length];
            try {
                iArr[sn3.f200932i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sn3.f200933j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[sn3.f200934k.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[sn3.f200935l.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[sn3.f200930g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[sn3.f200931h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final EnumC52075c getEGDSTextTheme(sn3 sn3Var) {
        switch (sn3Var == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sn3Var.ordinal()]) {
            case 1:
                return EnumC52075c.f208138i;
            case 2:
                return EnumC52075c.f208137h;
            case 3:
                return EnumC52075c.f208136g;
            case 4:
            case 5:
                return EnumC52075c.f208135f;
            case 6:
                return EnumC52075c.f208140k;
            default:
                return EnumC52075c.f208134e;
        }
    }
}
