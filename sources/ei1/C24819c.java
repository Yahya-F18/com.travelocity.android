package ei1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import ci1.LXOfferInputDataHelper;
import ci1.OfferTripAction;
import di1.C21906g;
import ei1.C24819c;
import gi1.C30152b;
import jh1.DialogData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import za3.C87006f;

/* compiled from: ActivityOfferDialogComponent.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljh1/c;", "data", "Lci1/i;", "lxOfferInputDataHelper", "Lgi1/b;", "lxOfferViewModelFactory", "Lkotlin/Function1;", "Lci1/o;", "", "onTripAction", "Lkotlin/Function0;", "onCloseClick", "b", "(Landroidx/compose/ui/Modifier;Ljh1/c;Lci1/i;Lgi1/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ei1.c */
/* loaded from: classes18.dex */
public final class C24819c {

    /* compiled from: ActivityOfferDialogComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ei1.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f88974d;

        /* renamed from: e */
        public final /* synthetic */ LXOfferInputDataHelper f88975e;

        /* renamed from: f */
        public final /* synthetic */ C30152b f88976f;

        /* renamed from: g */
        public final /* synthetic */ Function1<OfferTripAction, Unit> f88977g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, LXOfferInputDataHelper lXOfferInputDataHelper, C30152b c30152b, Function1<? super OfferTripAction, Unit> function1) {
            this.f88974d = modifier;
            this.f88975e = lXOfferInputDataHelper;
            this.f88976f = c30152b;
            this.f88977g = function1;
        }

        /* renamed from: h */
        public static final Unit m73630h(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m73631g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1726153864, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.dialog.ActivityOfferDialogComponent.<anonymous> (ActivityOfferDialogComponent.kt:30)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(this.f88974d, ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            Modifier modifier = this.f88974d;
            LXOfferInputDataHelper lXOfferInputDataHelper = this.f88975e;
            C30152b c30152b = this.f88976f;
            Function1<OfferTripAction, Unit> function1 = this.f88977g;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6667f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-1659324649);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ei1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24819c.a.m73630h((String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21906g.m64309m(modifier, lXOfferInputDataHelper, c30152b, null, (Function1) objMo12199O, function1, interfaceC3048a, 24576, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m73631g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m73627b(Modifier modifier, final DialogData dialogData, @NotNull final LXOfferInputDataHelper lxOfferInputDataHelper, @NotNull final C30152b lxOfferViewModelFactory, @NotNull final Function1<? super OfferTripAction, Unit> onTripAction, @NotNull final Function0<Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(lxOfferInputDataHelper, "lxOfferInputDataHelper");
        Intrinsics.checkNotNullParameter(lxOfferViewModelFactory, "lxOfferViewModelFactory");
        Intrinsics.checkNotNullParameter(onTripAction, "onTripAction");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1088728156);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dialogData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(lxOfferInputDataHelper) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(lxOfferViewModelFactory) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTripAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1088728156, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.dialog.ActivityOfferDialogComponent (ActivityOfferDialogComponent.kt:23)");
            }
            String title = dialogData != null ? dialogData.getTitle() : null;
            if (title == null) {
                title = "";
            }
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C87006f.m273044b(null, null, null, new AbstractC7990d.f(title, dialogData != null ? dialogData.getSubTitle() : null, null, null, null, false, null, false, 0.0f, null, null, onCloseClick, null, false, C76975c.m241308e(1726153864, true, new a(modifier4, lxOfferInputDataHelper, lxOfferViewModelFactory, onTripAction), interfaceC3048aMo12172C, 54), 14332, null), true, false, interfaceC3048a2, (AbstractC7990d.f.f41048q << 9) | 221184, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24819c.m73628c(modifier3, dialogData, lxOfferInputDataHelper, lxOfferViewModelFactory, onTripAction, onCloseClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m73628c(Modifier modifier, DialogData dialogData, LXOfferInputDataHelper lXOfferInputDataHelper, C30152b c30152b, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73627b(modifier, dialogData, lXOfferInputDataHelper, c30152b, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
