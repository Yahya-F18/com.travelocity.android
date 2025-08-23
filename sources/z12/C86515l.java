package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.ru0;
import md0.tu0;
import md0.yt0;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalImage;
import p485oo.ExperimentalMediaConfig;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import y12.MediaConfig;

/* compiled from: MediaMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Loo/c3;", "Ly12/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/c3;)Ly12/h0;", "Lmd0/yt0;", "Lqc3/a;", "ratioWhenUnsupported", "b", "(Lmd0/yt0;Lqc3/a;)Lqc3/a;", "Lmd0/tu0;", "Lqc3/f;", "e", "(Lmd0/tu0;)Lqc3/f;", "Lmd0/ru0;", "Lqc3/c;", "d", "(Lmd0/ru0;)Lqc3/c;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.l */
/* loaded from: classes19.dex */
public final class C86515l {

    /* compiled from: MediaMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z12.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f357010a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f357011b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f357012c;

        static {
            int[] iArr = new int[yt0.values().length];
            try {
                iArr[yt0.f206998o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yt0.f206995l.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yt0.f206997n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yt0.f206992i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[yt0.f206994k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[yt0.f206996m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[yt0.f206991h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[yt0.f206990g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[yt0.f206993j.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f357010a = iArr;
            int[] iArr2 = new int[tu0.values().length];
            try {
                iArr2[tu0.f201771g.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[tu0.f201775k.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[tu0.f201778n.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[tu0.f201772h.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[tu0.f201773i.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[tu0.f201777m.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[tu0.f201776l.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            f357011b = iArr2;
            int[] iArr3 = new int[ru0.values().length];
            try {
                iArr3[ru0.f199402h.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ru0.f199401g.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            f357012c = iArr3;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final MediaConfig m271510a(@NotNull ExperimentalMediaConfig experimentalMediaConfig) {
        Intrinsics.checkNotNullParameter(experimentalMediaConfig, "<this>");
        ExperimentalImage experimentalImage = experimentalMediaConfig.getImage().getExperimentalImage();
        return new MediaConfig(experimentalImage.getSource(), experimentalImage.getAspectRatio(), experimentalImage.getAspectRatioV2(), experimentalImage.getDescription(), experimentalImage.getImageFit(), experimentalImage.getPlaceholder(), experimentalImage.getRoundedCorner());
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC62199a m271511b(@NotNull yt0 yt0Var, @NotNull EnumC62199a ratioWhenUnsupported) {
        Intrinsics.checkNotNullParameter(yt0Var, "<this>");
        Intrinsics.checkNotNullParameter(ratioWhenUnsupported, "ratioWhenUnsupported");
        switch (a.f357010a[yt0Var.ordinal()]) {
            case 1:
                return EnumC62199a.f247568e;
            case 2:
                return EnumC62199a.f247569f;
            case 3:
                return EnumC62199a.f247570g;
            case 4:
                return EnumC62199a.f247571h;
            case 5:
                return EnumC62199a.f247572i;
            case 6:
                return EnumC62199a.f247573j;
            case 7:
                return EnumC62199a.f247574k;
            case 8:
                return EnumC62199a.f247575l;
            case 9:
                return EnumC62199a.f247576m;
            default:
                return ratioWhenUnsupported;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ EnumC62199a m271512c(yt0 yt0Var, EnumC62199a enumC62199a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            enumC62199a = EnumC62199a.f247575l;
        }
        return m271511b(yt0Var, enumC62199a);
    }

    @NotNull
    /* renamed from: d */
    public static final EnumC62201c m271513d(ru0 ru0Var) {
        int i14 = ru0Var == null ? -1 : a.f357012c[ru0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC62201c.f247587e : EnumC62201c.f247586d : EnumC62201c.f247587e;
    }

    @NotNull
    /* renamed from: e */
    public static final EGDSImageRoundCorner m271514e(tu0 tu0Var) {
        switch (tu0Var == null ? -1 : a.f357011b[tu0Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return new EGDSImageRoundCorner(EnumC62203e.f247606g, null, 2, null);
            case 4:
                return new EGDSImageRoundCorner(EnumC62203e.f247605f, C41063f.m123530q(EnumC62202d.f247601l, EnumC62202d.f247596g));
            case 5:
                return new EGDSImageRoundCorner(EnumC62203e.f247605f, C41063f.m123530q(EnumC62202d.f247601l, EnumC62202d.f247595f));
            case 6:
                return new EGDSImageRoundCorner(EnumC62203e.f247605f, C41063f.m123530q(EnumC62202d.f247600k, EnumC62202d.f247595f));
            case 7:
                return new EGDSImageRoundCorner(EnumC62203e.f247605f, C41063f.m123530q(EnumC62202d.f247600k, EnumC62202d.f247596g));
            default:
                return new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null);
        }
    }
}
