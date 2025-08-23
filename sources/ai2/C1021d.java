package ai2;

import ai2.C1021d;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AmenityData;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import vq1.C78228k;
import zh2.EnumC87377p;

/* compiled from: LodgingProductAmenitiesSection.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", "Lcd2/a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lzh2/p;", "lodgingProductCardType", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Ljava/util/List;Lzh2/p;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "amenityData", "e", "(Lcd2/a;)Lcd2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ai2.d */
/* loaded from: classes19.dex */
public final class C1021d {

    /* compiled from: LodgingProductAmenitiesSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ai2.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AmenityData> f5399d;

        /* renamed from: e */
        public final /* synthetic */ EnumC87377p f5400e;

        /* compiled from: LodgingProductAmenitiesSection.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ai2.d$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89053a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f5401a;

            static {
                int[] iArr = new int[EnumC87377p.values().length];
                try {
                    iArr[EnumC87377p.f361756d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC87377p.f361757e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f5401a = iArr;
            }
        }

        public a(List<AmenityData> list, EnumC87377p enumC87377p) {
            this.f5399d = list;
            this.f5400e = enumC87377p;
        }

        /* renamed from: i */
        public static final Modifier m3328i(final AmenityData amenityData, Modifier conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return C77028m.m241495c(conditional, new Function1() { // from class: ai2.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C1021d.a.m3329k(amenityData, (InterfaceC77038w) obj);
                }
            });
        }

        /* renamed from: k */
        public static final Unit m3329k(AmenityData amenityData, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            String title = amenityData.getIcon().getTitle();
            if (title == null) {
                title = "";
            }
            C77035t.m241632d0(clearAndSetSemantics, title);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m3330h(InterfaceC3048a interfaceC3048a, int i14) {
            AmenityData amenityDataM3325e;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            int i15 = 2;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1138863773, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.amenity.LodgingProductAmenitiesSection.<anonymous> (LodgingProductAmenitiesSection.kt:34)");
            }
            List<AmenityData> list = this.f5399d;
            EnumC87377p enumC87377p = this.f5400e;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (final AmenityData amenityData : list) {
                int i16 = C89053a.f5401a[enumC87377p.ordinal()];
                if (i16 == 1) {
                    amenityDataM3325e = amenityData;
                } else {
                    if (i16 != i15) {
                        throw new NoWhenBranchMatchedException();
                    }
                    amenityDataM3325e = C1021d.m3325e(amenityData);
                }
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b));
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048a2, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C62963h.m195963d(null, amenityDataM3325e.getIcon(), null, null, null, null, interfaceC3048a2, C62959d.f251130g << 3, 61);
                String text = amenityDataM3325e.getText();
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                boolean z14 = enumC87377p == EnumC87377p.f361757e;
                interfaceC3048a2.mo12271u(-1215904924);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(amenityData);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ai2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C1021d.a.m3328i(amenityData, (Modifier) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                C18465v0.m46468a(text, bVar, C78228k.m245701d(companion, z14, (Function1) objMo12199O), 0, 1, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 24576, 40);
                interfaceC3048a.mo12244l();
                arrayList.add(Unit.f159932a);
                interfaceC3048a2 = interfaceC3048a;
                i15 = 2;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m3330h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3322b(@org.jetbrains.annotations.NotNull final java.util.List<cd2.AmenityData> r17, @org.jetbrains.annotations.NotNull final zh2.EnumC87377p r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ai2.C1021d.m3322b(java.util.List, zh2.p, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m3323c(List list, EnumC87377p enumC87377p, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3322b(list, enumC87377p, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final AmenityData m3325e(AmenityData amenityData) {
        return AmenityData.m32350b(amenityData, null, new C62959d(amenityData.getIcon().getToken(), amenityData.getIcon().getContentDescription(), uh1.SMALL, amenityData.getIcon().getTheme(), amenityData.getIcon().getSpotLight(), null, 32, null), null, 5, null);
    }
}
