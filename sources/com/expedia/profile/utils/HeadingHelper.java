package com.expedia.profile.utils;

import b53.EnumC6044a;
import com.expedia.bookings.apollographql.type.EGDSHeadingStyle;
import com.expedia.bookings.data.sdui.profile.HeadingStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HeadingHelper.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/utils/HeadingHelper;", "", "<init>", "()V", "Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;", "gqlStyle", "Lcom/expedia/bookings/data/sdui/profile/HeadingStyle;", "transformGQLtoSDUI", "(Lcom/expedia/bookings/apollographql/type/EGDSHeadingStyle;)Lcom/expedia/bookings/data/sdui/profile/HeadingStyle;", "style", "Lb53/a;", "getBaseStyle", "(Lcom/expedia/bookings/data/sdui/profile/HeadingStyle;)Lb53/a;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class HeadingHelper {
    public static final int $stable = 0;

    /* compiled from: HeadingHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EGDSHeadingStyle.values().length];
            try {
                iArr[EGDSHeadingStyle.f48177H1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EGDSHeadingStyle.f48178H2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EGDSHeadingStyle.f48179H3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EGDSHeadingStyle.f48180H4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EGDSHeadingStyle.f48181H5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EGDSHeadingStyle.f48182H6.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EGDSHeadingStyle.f48183H7.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EGDSHeadingStyle.f48184H8.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EGDSHeadingStyle.UNKNOWN__.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HeadingStyle.values().length];
            try {
                iArr2[HeadingStyle.f48314H1.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[HeadingStyle.f48315H2.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[HeadingStyle.f48316H3.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[HeadingStyle.f48317H4.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[HeadingStyle.f48318H5.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[HeadingStyle.f48319H6.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[HeadingStyle.f48320H7.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[HeadingStyle.f48321H8.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[HeadingStyle.UNKNOWN__.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public final EnumC6044a getBaseStyle(@NotNull HeadingStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        switch (WhenMappings.$EnumSwitchMapping$1[style.ordinal()]) {
            case 1:
            case 2:
                return EnumC6044a.f31673h;
            case 3:
                return EnumC6044a.f31674i;
            case 4:
                return EnumC6044a.f31675j;
            case 5:
                return EnumC6044a.f31676k;
            case 6:
                return EnumC6044a.f31677l;
            case 7:
                return EnumC6044a.f31678m;
            case 8:
                return EnumC6044a.f31679n;
            case 9:
                return EnumC6044a.f31672g;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public final HeadingStyle transformGQLtoSDUI(EGDSHeadingStyle gqlStyle) {
        switch (gqlStyle == null ? -1 : WhenMappings.$EnumSwitchMapping$0[gqlStyle.ordinal()]) {
            case -1:
            case 9:
                return HeadingStyle.f48316H3;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return HeadingStyle.f48314H1;
            case 2:
                return HeadingStyle.f48315H2;
            case 3:
                return HeadingStyle.f48316H3;
            case 4:
                return HeadingStyle.f48317H4;
            case 5:
                return HeadingStyle.f48318H5;
            case 6:
                return HeadingStyle.f48319H6;
            case 7:
                return HeadingStyle.f48320H7;
            case 8:
                return HeadingStyle.f48321H8;
        }
    }
}
