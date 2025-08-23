package yj1;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import bk1.C6677a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import ge.EgdsImageCard;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import ok1.C57833a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p378kc.AffiliateCollectionResponse;
import p658v0.C76975c;
import qc3.EnumC62199a;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import xa3.C81911b;
import yj1.C85589f;

/* compiled from: CollectionListItem.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkc/x$f;", "itemData", "", "b", "(Lkc/x$f;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yj1.f */
/* loaded from: classes18.dex */
public final class C85589f {

    /* compiled from: CollectionListItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yj1.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliateCollectionResponse.List f353110d;

        /* renamed from: e */
        public final /* synthetic */ Context f353111e;

        /* compiled from: CollectionListItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yj1.f$a$a, reason: collision with other inner class name */
        public static final class C90341a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AffiliateCollectionResponse.List f353112d;

            public C90341a(AffiliateCollectionResponse.List list) {
                this.f353112d = list;
            }

            /* renamed from: a */
            public final void m268875a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1870733013, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.CollectionListItem.<anonymous>.<anonymous> (CollectionListItem.kt:42)");
                }
                AffiliateCollectionResponse.List list = this.f353112d;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                String title = list.getCard().getEgdsImageCard().getTitle();
                interfaceC3048a.mo12271u(-990709257);
                if (title != null) {
                    C18465v0.m46468a(title, new AbstractC52073a.f(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), null, C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a, (AbstractC52073a.f.f208130f << 3) | 27648, 36);
                }
                interfaceC3048a.mo12262r();
                String subTitle = list.getCard().getEgdsImageCard().getSubTitle();
                interfaceC3048a.mo12271u(-990688617);
                if (subTitle != null) {
                    C18465v0.m46468a(subTitle, new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m268875a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: CollectionListItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: yj1.f$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AffiliateCollectionResponse.List f353113d;

            /* renamed from: e */
            public final /* synthetic */ Context f353114e;

            public b(AffiliateCollectionResponse.List list, Context context) {
                this.f353113d = list;
                this.f353114e = context;
            }

            /* renamed from: h */
            public static final Unit m268877h(AffiliateCollectionResponse.List list, Context context) {
                String id4 = list.getCard().getEgdsImageCard().getId();
                if (id4 != null) {
                    C6677a.m29001a(context, id4);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m268878g(InterfaceC3048a interfaceC3048a, int i14) {
                Image image;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(528935971, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.CollectionListItem.<anonymous>.<anonymous> (CollectionListItem.kt:66)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a.mo12271u(1337975953);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f353113d) | interfaceC3048a.mo12203Q(this.f353114e);
                final AffiliateCollectionResponse.List list = this.f353113d;
                final Context context = this.f353114e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: yj1.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C85589f.a.b.m268877h(list, context);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
                AffiliateCollectionResponse.List list2 = this.f353113d;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM8471d);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2024l c2024l = C2024l.f10204a;
                EgdsImageCard.Image image2 = list2.getCard().getEgdsImageCard().getImage();
                C18399a0.m45666b(C57833a.m180924a((image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g()), C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "propertyImageCollectionImage"), null, null, EnumC62199a.f247569f, null, null, 0, false, null, null, null, null, interfaceC3048a, 24624, 0, 8172);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m268878g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(AffiliateCollectionResponse.List list, Context context) {
            this.f353110d = list;
            this.f353111e = context;
        }

        /* renamed from: a */
        public final void m268874a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(247115627, i14, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.CollectionListItem.<anonymous> (CollectionListItem.kt:39)");
            }
            C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(1870733013, true, new C90341a(this.f353110d), interfaceC3048a, 54))), null, C76975c.m241308e(528935971, true, new b(this.f353110d, this.f353111e), interfaceC3048a, 54), interfaceC3048a, AbstractC6422c.a.f33425b | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m268874a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m268872b(@NotNull final AffiliateCollectionResponse.List itemData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1899641933);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(itemData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1899641933, i15, -1, "com.eg.shareduicomponents.affiliate.collectionlist.ui.CollectionListItem (CollectionListItem.kt:31)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(247115627, true, new a(itemData, context), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), null, null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yj1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85589f.m268873c(itemData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m268873c(AffiliateCollectionResponse.List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m268872b(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
