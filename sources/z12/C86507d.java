package z12;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ku0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p485oo.ExperimentalCardConfig;
import sb3.EnumC68177b;
import y12.CardConfig;
import y12.FeaturedImage;

/* compiled from: CardMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Loo/l;", "Ly12/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/l;)Ly12/c;", "Lmd0/ku0;", "Ll2/h;", "d", "(Lmd0/ku0;Landroidx/compose/runtime/a;I)Ll2/h;", "Loo/l$b;", "Ly12/u;", "b", "(Loo/l$b;)Ly12/u;", "", "Lsb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lsb3/b;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.d */
/* loaded from: classes19.dex */
public final class C86507d {

    /* compiled from: CardMapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z12.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f357005a;

        static {
            int[] iArr = new int[ku0.values().length];
            try {
                iArr[ku0.f194576g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ku0.f194577h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ku0.f194578i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ku0.f194579j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ku0.f194580k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ku0.f194581l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ku0.f194582m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ku0.f194583n.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ku0.f194584o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ku0.f194585p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ku0.f194586q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ku0.f194587r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ku0.f194588s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ku0.f194589t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ku0.f194592w.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ku0.f194593x.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ku0.f194594y.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ku0.f194595z.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ku0.f194570B.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ku0.f194569A.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ku0.f194590u.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ku0.f194591v.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            f357005a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final CardConfig m271467a(@NotNull ExperimentalCardConfig experimentalCardConfig) {
        Intrinsics.checkNotNullParameter(experimentalCardConfig, "<this>");
        boolean padded = experimentalCardConfig.getPadded();
        boolean overflow = experimentalCardConfig.getOverflow();
        boolean selected = experimentalCardConfig.getSelected();
        boolean border = experimentalCardConfig.getBorder();
        String background = experimentalCardConfig.getBackground();
        ExperimentalCardConfig.FeaturedImage featuredImage = experimentalCardConfig.getFeaturedImage();
        return new CardConfig(padded, null, featuredImage != null ? m271468b(featuredImage) : null, null, overflow, selected, border, background, experimentalCardConfig.getSize());
    }

    @NotNull
    /* renamed from: b */
    public static final FeaturedImage m271468b(@NotNull ExperimentalCardConfig.FeaturedImage featuredImage) {
        Intrinsics.checkNotNullParameter(featuredImage, "<this>");
        return new FeaturedImage(featuredImage.getImage().m120541e(), featuredImage.getImage().m120543g(), featuredImage.getImage().m120540d());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @NotNull
    /* renamed from: c */
    public static final EnumC68177b m271469c(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1840207538:
                    if (str.equals("global-loyalty-standard")) {
                        return EnumC68177b.f272717i;
                    }
                    break;
                case -1597441136:
                    if (str.equals("placeholder-dark")) {
                        return EnumC68177b.f272716h;
                    }
                    break;
                case -1222074480:
                    if (str.equals("global-loyalty-extra-high")) {
                        return EnumC68177b.f272721m;
                    }
                    break;
                case -817598092:
                    if (str.equals("secondary")) {
                        return EnumC68177b.f272714f;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return EnumC68177b.f272722n;
                    }
                    break;
                case -505555866:
                    if (str.equals("global-loyalty-middle")) {
                        return EnumC68177b.f272719k;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return EnumC68177b.f272713e;
                    }
                    break;
                case 737411619:
                    if (str.equals("global-loyalty-low")) {
                        return EnumC68177b.f272718j;
                    }
                    break;
                case 1384798387:
                    if (str.equals("global-loyalty-high")) {
                        return EnumC68177b.f272720l;
                    }
                    break;
                case 2026548284:
                    if (str.equals("placeholder-light")) {
                        return EnumC68177b.f272715g;
                    }
                    break;
            }
        }
        return EnumC68177b.f272713e;
    }

    /* renamed from: d */
    public static final C42759h m271470d(ku0 ku0Var, InterfaceC3048a interfaceC3048a, int i14) {
        C42759h c42759hM134760k;
        interfaceC3048a.mo12271u(857455306);
        if (C3049b.m12463J()) {
            C3049b.m12472S(857455306, i14, -1, "com.eg.shareduicomponents.fastTrack.domain.mappers.toEGDSDimens (CardMapper.kt:27)");
        }
        switch (ku0Var != null ? a.f357005a[ku0Var.ordinal()] : -1) {
            case 1:
                interfaceC3048a.mo12271u(178735742);
                float fM48287W4 = C18518c.f60317a.m48287W4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48287W4);
                break;
            case 2:
                interfaceC3048a.mo12271u(178738015);
                float fM48231P4 = C18518c.f60317a.m48231P4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48231P4);
                break;
            case 3:
                interfaceC3048a.mo12271u(178740286);
                float fM48207M4 = C18518c.f60317a.m48207M4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48207M4);
                break;
            case 4:
                interfaceC3048a.mo12271u(178742241);
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                float fM134762p = C42759h.m134762p(c18518c.m48159G4(interfaceC3048a, i15) + c18518c.m48287W4(interfaceC3048a, i15));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p);
                break;
            case 5:
                interfaceC3048a.mo12271u(178745119);
                C18518c c18518c2 = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                float fM134762p2 = C42759h.m134762p(c18518c2.m48302Y4(interfaceC3048a, i16) + c18518c2.m48215N4(interfaceC3048a, i16));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p2);
                break;
            case 6:
                interfaceC3048a.mo12271u(178748350);
                float fM48302Y4 = C18518c.f60317a.m48302Y4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48302Y4);
                break;
            case 7:
                interfaceC3048a.mo12271u(178750497);
                C18518c c18518c3 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                float fM134762p3 = C42759h.m134762p(c18518c3.m48404l4(interfaceC3048a, i17) + c18518c3.m48271U4(interfaceC3048a, i17));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p3);
                break;
            case 8:
                interfaceC3048a.mo12271u(178753825);
                C18518c c18518c4 = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                float fM134762p4 = C42759h.m134762p(c18518c4.m48420n4(interfaceC3048a, i18) + c18518c4.m48199L4(interfaceC3048a, i18));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p4);
                break;
            case 9:
                interfaceC3048a.mo12271u(178757375);
                float fM48452r4 = C18518c.f60317a.m48452r4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48452r4);
                break;
            case 10:
                interfaceC3048a.mo12271u(178759871);
                float fM48420n4 = C18518c.f60317a.m48420n4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48420n4);
                break;
            case 11:
                interfaceC3048a.mo12271u(178762367);
                float fM48436p4 = C18518c.f60317a.m48436p4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48436p4);
                break;
            case 12:
                interfaceC3048a.mo12271u(178764510);
                float fM48255S4 = C18518c.f60317a.m48255S4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48255S4);
                break;
            case 13:
                interfaceC3048a.mo12271u(178766240);
                C18518c c18518c5 = C18518c.f60317a;
                int i19 = C18518c.f60318b;
                float fM134762p5 = C42759h.m134762p(c18518c5.m48207M4(interfaceC3048a, i19) + c18518c5.m48444q4(interfaceC3048a, i19));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p5);
                break;
            case 14:
                interfaceC3048a.mo12271u(178769184);
                C18518c c18518c6 = C18518c.f60317a;
                int i24 = C18518c.f60318b;
                float fM134762p6 = C42759h.m134762p(c18518c6.m48207M4(interfaceC3048a, i24) + c18518c6.m48484v4(interfaceC3048a, i24));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p6);
                break;
            case 15:
                interfaceC3048a.mo12271u(178772127);
                C18518c c18518c7 = C18518c.f60317a;
                int i25 = C18518c.f60318b;
                float fM134762p7 = C42759h.m134762p(c18518c7.m48151F4(interfaceC3048a, i25) + c18518c7.m48247R4(interfaceC3048a, i25));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p7);
                break;
            case 16:
                interfaceC3048a.mo12271u(178775679);
                float fM48159G4 = C18518c.f60317a.m48159G4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48159G4);
                break;
            case 17:
                interfaceC3048a.mo12271u(178777790);
                float fM48444q4 = C18518c.f60317a.m48444q4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48444q4);
                break;
            case 18:
                interfaceC3048a.mo12271u(178780030);
                float fM48127C4 = C18518c.f60317a.m48127C4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48127C4);
                break;
            case 19:
                interfaceC3048a.mo12271u(178782431);
                float fM48119B4 = C18518c.f60317a.m48119B4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48119B4);
                break;
            case 20:
                interfaceC3048a.mo12271u(178784705);
                C18518c c18518c8 = C18518c.f60317a;
                int i26 = C18518c.f60318b;
                float fM134762p8 = C42759h.m134762p(c18518c8.m48500x4(interfaceC3048a, i26) + c18518c8.m48271U4(interfaceC3048a, i26));
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM134762p8);
                break;
            case 21:
                interfaceC3048a.mo12271u(178787870);
                float fM48151F4 = C18518c.f60317a.m48151F4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48151F4);
                break;
            case 22:
                interfaceC3048a.mo12271u(178790142);
                float fM48175I4 = C18518c.f60317a.m48175I4(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
                c42759hM134760k = C42759h.m134760k(fM48175I4);
                break;
            default:
                interfaceC3048a.mo12271u(1247552744);
                interfaceC3048a.mo12262r();
                c42759hM134760k = null;
                break;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c42759hM134760k;
    }
}
