package com.expedia.performance.rum.utils;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72638b0;
import tj0.EnumC72665t;
import tj0.EnumC72666u;
import tj0.EnumC72667v;
import tj0.InterfaceC72669x;
import zg0.EnumC87224c;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;

/* compiled from: EgCoreToDatadogTypeConverter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ltj0/u;", "Lzg0/c;", "toDatadogRumActionType", "(Ltj0/u;)Lzg0/c;", "Ltj0/t;", "(Ltj0/t;)Lzg0/c;", "Ltj0/v;", "Lzg0/e;", "toDatadogRumErrorSource", "(Ltj0/v;)Lzg0/e;", "Ltj0/x$b;", "Lzg0/j;", "toDatadogRumResourceMethod", "(Ltj0/x$b;)Lzg0/j;", "Ltj0/b0;", "Lzg0/i;", "toDatadogRumResourceKind", "(Ltj0/b0;)Lzg0/i;", "PerformanceTracker_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class EgCoreToDatadogTypeConverterKt {

    /* compiled from: EgCoreToDatadogTypeConverter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[EnumC72666u.values().length];
            try {
                iArr[EnumC72666u.f293443d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC72666u.f293444e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC72666u.f293445f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC72665t.values().length];
            try {
                iArr2[EnumC72665t.f293435d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC72665t.f293436e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC72665t.f293437f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC72665t.f293438g.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC72665t.f293439h.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC72665t.f293440i.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC72667v.values().length];
            try {
                iArr3[EnumC72667v.f293448d.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC72667v.f293449e.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC72667v.f293450f.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC72667v.f293451g.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC72667v.f293452h.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[EnumC72667v.f293453i.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InterfaceC72669x.b.values().length];
            try {
                iArr4[InterfaceC72669x.b.f293471e.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293470d.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293473g.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293474h.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293472f.ordinal()] = 5;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293475i.ordinal()] = 6;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293477k.ordinal()] = 7;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293476j.ordinal()] = 8;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[InterfaceC72669x.b.f293478l.ordinal()] = 9;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[EnumC72638b0.values().length];
            try {
                iArr5[EnumC72638b0.f293340e.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[EnumC72638b0.f293342g.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[EnumC72638b0.f293343h.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[EnumC72638b0.f293344i.ordinal()] = 4;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr5[EnumC72638b0.f293345j.ordinal()] = 5;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr5[EnumC72638b0.f293346k.ordinal()] = 6;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr5[EnumC72638b0.f293347l.ordinal()] = 7;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr5[EnumC72638b0.f293341f.ordinal()] = 8;
            } catch (NoSuchFieldError unused32) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    @NotNull
    public static final EnumC87224c toDatadogRumActionType(@NotNull EnumC72666u enumC72666u) {
        Intrinsics.checkNotNullParameter(enumC72666u, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[enumC72666u.ordinal()];
        if (i14 == 1) {
            return EnumC87224c.SCROLL;
        }
        if (i14 == 2) {
            return EnumC87224c.SWIPE;
        }
        if (i14 == 3) {
            return EnumC87224c.CUSTOM;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final EnumC87226e toDatadogRumErrorSource(@NotNull EnumC72667v enumC72667v) {
        Intrinsics.checkNotNullParameter(enumC72667v, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$2[enumC72667v.ordinal()]) {
            case 1:
                return EnumC87226e.NETWORK;
            case 2:
                return EnumC87226e.SOURCE;
            case 3:
                return EnumC87226e.CONSOLE;
            case 4:
                return EnumC87226e.LOGGER;
            case 5:
                return EnumC87226e.AGENT;
            case 6:
                return EnumC87226e.WEBVIEW;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final EnumC87230i toDatadogRumResourceKind(@NotNull EnumC72638b0 enumC72638b0) {
        Intrinsics.checkNotNullParameter(enumC72638b0, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$4[enumC72638b0.ordinal()]) {
            case 1:
                return EnumC87230i.NATIVE;
            case 2:
                return EnumC87230i.IMAGE;
            case 3:
                return EnumC87230i.JS;
            case 4:
                return EnumC87230i.FONT;
            case 5:
                return EnumC87230i.CSS;
            case 6:
                return EnumC87230i.MEDIA;
            case 7:
                return EnumC87230i.OTHER;
            case 8:
                return EnumC87230i.UNKNOWN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final EnumC87231j toDatadogRumResourceMethod(@NotNull InterfaceC72669x.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$3[bVar.ordinal()]) {
            case 1:
                return EnumC87231j.GET;
            case 2:
                return EnumC87231j.POST;
            case 3:
                return EnumC87231j.PUT;
            case 4:
                return EnumC87231j.DELETE;
            case 5:
                return EnumC87231j.HEAD;
            case 6:
                return EnumC87231j.PATCH;
            case 7:
                return EnumC87231j.OPTIONS;
            case 8:
                return EnumC87231j.TRACE;
            case 9:
                return EnumC87231j.CONNECT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final EnumC87224c toDatadogRumActionType(@NotNull EnumC72665t enumC72665t) {
        Intrinsics.checkNotNullParameter(enumC72665t, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[enumC72665t.ordinal()]) {
            case 1:
                return EnumC87224c.TAP;
            case 2:
                return EnumC87224c.SCROLL;
            case 3:
                return EnumC87224c.SWIPE;
            case 4:
                return EnumC87224c.CLICK;
            case 5:
                return EnumC87224c.BACK;
            case 6:
                return EnumC87224c.CUSTOM;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
