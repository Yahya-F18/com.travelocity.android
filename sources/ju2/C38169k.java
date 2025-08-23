package ju2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import iu2.C35603h;
import iu2.EnumC35595d;
import iu2.GalleryMedia;
import iu2.ImageCarouselSheet;
import iu2.InterfaceC35609k;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ku2.EnumC42182a;
import md3.AbstractC52073a;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pd3.EnumC59952a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;

/* compiled from: GroupImage.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001ai\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c²\u0006\u000e\u0010\u001b\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Liu2/c;", "media", "Landroidx/compose/ui/Modifier;", "modifier", "Lku2/a;", "galleryListType", "", "showDescription", "includeTopPadding", "shouldEllipsizeText", "Liu2/i;", "carouselSheet", "Lkotlin/Function2;", "Lk50/c;", "Liu2/k;", "", "trackEvent", "h", "(Liu2/c;Landroidx/compose/ui/Modifier;Lku2/a;ZZZLiu2/i;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "onGalleryItemClick", "r", "(Liu2/c;ZLku2/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "description", "o", "(ZLjava/lang/String;ZLandroidx/compose/runtime/a;I)V", "showCarousel", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ju2.k */
/* loaded from: classes2.dex */
public final class C38169k {

    /* compiled from: GroupImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ju2.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f147649a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f147650b;

        static {
            int[] iArr = new int[EnumC42182a.values().length];
            try {
                iArr[EnumC42182a.f167301e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42182a.f167302f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f147649a = iArr;
            int[] iArr2 = new int[EnumC35595d.values().length];
            try {
                iArr2[EnumC35595d.f136089d.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC35595d.f136090e.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f147650b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0117  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114340h(@org.jetbrains.annotations.NotNull final iu2.GalleryMedia r19, androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final ku2.EnumC42182a r21, final boolean r22, final boolean r23, boolean r24, @org.jetbrains.annotations.NotNull final iu2.ImageCarouselSheet r25, kotlin.jvm.functions.Function2<? super k50.TripsUIClickstreamAnalytics, ? super iu2.InterfaceC35609k, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ju2.C38169k.m114340h(iu2.c, androidx.compose.ui.Modifier, ku2.a, boolean, boolean, boolean, iu2.i, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m114341i(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC35609k interfaceC35609k) {
        Intrinsics.checkNotNullParameter(interfaceC35609k, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m114342j(InterfaceC53449i1 interfaceC53449i1) {
        m114345m(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m114343k(GalleryMedia galleryMedia, Modifier modifier, EnumC42182a enumC42182a, boolean z14, boolean z15, boolean z16, ImageCarouselSheet imageCarouselSheet, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114340h(galleryMedia, modifier, enumC42182a, z14, z15, z16, imageCarouselSheet, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m114344l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final void m114345m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m114346n(GalleryMedia galleryMedia, Function2 function2, InterfaceC53449i1 interfaceC53449i1) {
        GalleryMedia.Action action = galleryMedia.getAction();
        if (action != null) {
            function2.invoke(action.getClickStreamAnalytics(), InterfaceC35609k.d.f136140a);
            m114345m(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m114347o(final boolean z14, final String str, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1021869226);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1021869226, i15, -1, "com.eg.shareduicomponents.trips.gallery.components.MediaDescriptionSection (GroupImage.kt:133)");
            }
            if (z14 && str != null) {
                Pair pair = z15 ? new Pair(1, C33529t.m99596d(C33529t.INSTANCE.m99604b())) : new Pair(Integer.MAX_VALUE, C33529t.m99596d(C33529t.INSTANCE.m99603a()));
                int iIntValue = ((Number) pair.m122967a()).intValue();
                int value = ((C33529t) pair.m122968b()).getValue();
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "gallery-item-text-tag");
                interfaceC3048aMo12172C.mo12271u(987161894);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ju2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38169k.m114348p((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), value, iIntValue, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ju2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38169k.m114349q(z14, str, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m114348p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m114349q(boolean z14, String str, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114347o(z14, str, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m114350r(final GalleryMedia galleryMedia, final boolean z14, final EnumC42182a enumC42182a, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        EnumC62199a enumC62199a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-763187629);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(galleryMedia) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC42182a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-763187629, i15, -1, "com.eg.shareduicomponents.trips.gallery.components.MediaSection (GroupImage.kt:78)");
            }
            int i16 = a.f147650b[galleryMedia.getMediaType().ordinal()];
            if (i16 == 1) {
                int i17 = i15;
                interfaceC3048aMo12172C.mo12271u(1267587961);
                Modifier.Companion companion = Modifier.INSTANCE;
                if (z14) {
                    interfaceC3048aMo12172C.mo12271u(-1206032282);
                    fM48461s5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1206030682);
                    fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                    interfaceC3048aMo12172C.mo12262r();
                }
                Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12844b(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, fM48461s5, 0.0f, 0.0f, 13, null), 0.0f, 1, null)), "group-image-tag");
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(galleryMedia.getUrl(), false, null, false, 14, null);
                String description = galleryMedia.getDescription();
                int i18 = a.f147649a[enumC42182a.ordinal()];
                if (i18 == 1) {
                    enumC62199a = EnumC62199a.f247571h;
                } else {
                    if (i18 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    enumC62199a = EnumC62199a.f247572i;
                }
                C18399a0.m45666b(remote, modifierM15206a, description, null, enumC62199a, null, null, 0, false, function0, null, null, null, interfaceC3048aMo12172C, (i17 << 18) & 1879048192, 0, 7656);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(-1206036969);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1268381096);
                if (enumC42182a == EnumC42182a.f167301e) {
                    interfaceC3048aMo12172C.mo12271u(1268720205);
                    int i19 = i15;
                    C35603h.m106322c(galleryMedia.getThumbnail(), galleryMedia.getUrl(), z14, EnumC62199a.f247571h, EnumC59952a.f238315h, function0, null, interfaceC3048aMo12172C, ((i19 << 3) & 896) | 27648 | ((i19 << 6) & 458752), 64);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    int i24 = i15;
                    if (enumC42182a == EnumC42182a.f167302f) {
                        interfaceC3048aMo12172C.mo12271u(1269175533);
                        C35603h.m106322c(galleryMedia.getThumbnail(), galleryMedia.getUrl(), z14, EnumC62199a.f247572i, EnumC59952a.f238316i, function0, null, interfaceC3048aMo12172C, ((i24 << 3) & 896) | 27648 | ((i24 << 6) & 458752), 64);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(1269567621);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ju2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38169k.m114351s(galleryMedia, z14, enumC42182a, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m114351s(GalleryMedia galleryMedia, boolean z14, EnumC42182a enumC42182a, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114350r(galleryMedia, z14, enumC42182a, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
