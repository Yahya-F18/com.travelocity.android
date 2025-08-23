package com.p063eg.shareduicomponents.flights.internal.flightsPhrase;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.flights.internal.flightsPhrase.AbstractC9226a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsPhrase;
import p714wr.FlightsPhraseDialogNode;
import p714wr.FlightsPhraseLinkNode;
import p714wr.FlightsPhraseTextNode;
import s72.C68037m;

/* compiled from: FlightsPhrase.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a9\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00140\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aO\u0010\u001b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u000f2\u001e\u0010\u001a\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00140\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aW\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00140\u00132\u001e\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00140\u00132\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 \u001ag\u0010(\u001a\u00020\u00062\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160\u00142\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0004\u0012\u00020$0\"2\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00152\u0006\u0010'\u001a\u00020\u0016H\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lwr/tb;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "Lkotlin/Function0;", "", "dialogActions", "g", "(Lwr/tb;Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "content", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lwr/tb$a;", "contents", "Lcom/eg/shareduicomponents/flights/internal/flightsPhrase/a;", "m", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "listOfCompleteFlightsPhraseParts", "", "Lkotlin/Triple;", "", "", "o", "(Ljava/util/List;)Ljava/util/List;", "spannableType", "spannableInfo", "p", "(Lcom/eg/shareduicomponents/flights/internal/flightsPhrase/a;Ljava/util/List;)Ljava/util/List;", "listToAdd", TextNodeElement.JSON_PROPERTY_TEXT, "n", "(Ljava/util/List;Ljava/lang/String;Lcom/eg/shareduicomponents/flights/internal/flightsPhrase/a;)Ljava/util/List;", "slicedText", "Lkotlin/Pair;", "", "Lmd3/c;", "style", "delimeter", "finalWordIndex", "j", "(Lkotlin/Triple;Lkotlin/Pair;Ljava/util/List;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes19.dex */
public final class FlightsPhraseKt {

    /* compiled from: FlightsPhrase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseKt$a */
    public static final class C9225a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Triple<String, AbstractC9226a, Boolean>> f45371d;

        /* renamed from: e */
        public final /* synthetic */ FlightsPhrase f45372e;

        /* renamed from: f */
        public final /* synthetic */ EnumC52075c f45373f;

        /* renamed from: g */
        public final /* synthetic */ List<Function0<Unit>> f45374g;

        /* JADX WARN: Multi-variable type inference failed */
        public C9225a(List<Triple<String, AbstractC9226a, Boolean>> list, FlightsPhrase flightsPhrase, EnumC52075c enumC52075c, List<? extends Function0<Unit>> list2) {
            this.f45371d = list;
            this.f45372e = flightsPhrase;
            this.f45373f = enumC52075c;
            this.f45374g = list2;
        }

        /* renamed from: a */
        public final void m36277a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1265659944, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhrase.<anonymous> (FlightsPhrase.kt:28)");
            }
            List<Triple<String, AbstractC9226a, Boolean>> list = this.f45371d;
            FlightsPhrase flightsPhrase = this.f45372e;
            EnumC52075c enumC52075c = this.f45373f;
            List<Function0<Unit>> list2 = this.f45374g;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                FlightsPhraseKt.m36268j((Triple) obj, new Pair(flightsPhrase.getSize(), enumC52075c), list2, flightsPhrase.getDelimeter(), i15 == C41063f.m123529p(list), interfaceC3048a, 0);
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m36277a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m36263e(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-233719539);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-233719539, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.CustomFlightsPhraseLayout (FlightsPhrase.kt:41)");
            }
            interfaceC3048aMo12172C.mo12271u(-892517838);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = FlightsPhraseKt$CustomFlightsPhraseLayout$1$1.f45370a;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC3321k0 interfaceC3321k0 = (InterfaceC3321k0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int i18 = ((i16 >> 3) & 14) | 384 | ((i16 << 3) & 112);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            int i19 = ((i18 << 6) & 896) | 6;
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i19 >> 6) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsPhraseKt.m36264f(modifier, function2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m36264f(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36263e(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m36265g(@NotNull final FlightsPhrase data, Modifier modifier, List<? extends Function0<Unit>> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(671220095);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                list = C41063f.m123527n();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(671220095, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhrase (FlightsPhrase.kt:18)");
            }
            EnumC52075c enumC52075cM213518a = C68037m.m213518a(data.getTheme());
            List<Triple<String, AbstractC9226a, Boolean>> listM36273o = m36273o(m36271m(data.m255179c(), interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12271u(1843925198);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsPhraseKt.m36266h(data, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m36263e(C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null), C76975c.m241308e(1265659944, true, new C9225a(listM36273o, data, enumC52075cM213518a, list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final List<? extends Function0<Unit>> list2 = list;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsPhraseKt.m36267i(data, modifier2, list2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m36266h(FlightsPhrase flightsPhrase, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, flightsPhrase.getCompleteText());
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m36267i(FlightsPhrase flightsPhrase, Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m36265g(flightsPhrase, modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m36268j(final Triple<String, ? extends AbstractC9226a, Boolean> triple, final Pair<Integer, ? extends EnumC52075c> pair, final List<? extends Function0<Unit>> list, final String str, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        Triple<String, ? extends AbstractC9226a, Boolean> triple2;
        int i15;
        List<? extends Function0<Unit>> list2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1910680820);
        if ((i14 & 6) == 0) {
            triple2 = triple;
            i15 = (interfaceC3048aMo12172C.mo12268t(triple2) ? 4 : 2) | i14;
        } else {
            triple2 = triple;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(pair) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            list2 = list;
            i15 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1910680820, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.SlicedFlightsPhrasePart (FlightsPhrase.kt:197)");
            }
            AbstractC9226a abstractC9226aM122989e = triple2.m122989e();
            if (abstractC9226aM122989e instanceof AbstractC9226a.c) {
                interfaceC3048aMo12172C.mo12271u(-911309238);
                String strM122988d = triple2.m122988d();
                AbstractC9226a abstractC9226aM122989e2 = triple2.m122989e();
                Intrinsics.m123813h(abstractC9226aM122989e2, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseContentType.FlightsPhraseTextNode");
                C9227a0.m36282b(strM122988d, ((AbstractC9226a.c) abstractC9226aM122989e2).getData(), pair, interfaceC3048aMo12172C, (i15 << 3) & 896);
                if (triple2.m122990f().booleanValue() && !z14) {
                    C18465v0.m46468a(str != null ? str : "", new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC9226aM122989e instanceof AbstractC9226a.b) {
                interfaceC3048aMo12172C.mo12271u(-910879361);
                String strM122988d2 = triple2.m122988d();
                AbstractC9226a abstractC9226aM122989e3 = triple2.m122989e();
                Intrinsics.m123813h(abstractC9226aM122989e3, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseContentType.FlightsPhraseLinkNode");
                C9248v.m36307h(strM122988d2, ((AbstractC9226a.b) abstractC9226aM122989e3).getData(), triple2.m122990f().booleanValue(), interfaceC3048aMo12172C, 0);
                if (triple2.m122990f().booleanValue() && !z14) {
                    C18465v0.m46468a(str != null ? str : "", new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(abstractC9226aM122989e instanceof AbstractC9226a.a)) {
                    interfaceC3048aMo12172C.mo12271u(247695818);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-910435131);
                String strM122988d3 = triple2.m122988d();
                AbstractC9226a abstractC9226aM122989e4 = triple2.m122989e();
                Intrinsics.m123813h(abstractC9226aM122989e4, "null cannot be cast to non-null type com.eg.shareduicomponents.flights.internal.flightsPhrase.FlightsPhraseContentType.FlightsPhraseDialogNode");
                C9235i.m36296m(strM122988d3, ((AbstractC9226a.a) abstractC9226aM122989e4).getData(), triple2.m122990f().booleanValue(), list2, pair, interfaceC3048aMo12172C, ((i15 << 9) & 57344) | ((i15 << 3) & 7168));
                if (triple.m122990f().booleanValue() && !z14) {
                    C18465v0.m46468a(str != null ? str : "", new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
                }
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.flights.internal.flightsPhrase.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsPhraseKt.m36269k(triple, pair, list, str, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m36269k(Triple triple, Pair pair, List list, String str, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m36268j(triple, pair, list, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final List<AbstractC9226a> m36271m(List<FlightsPhrase.Item> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1594670089);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1594670089, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsPhrase.flightsPhraseTypes (FlightsPhrase.kt:96)");
        }
        ArrayList arrayList = new ArrayList();
        for (FlightsPhrase.Item item : list) {
            FlightsPhraseTextNode flightsPhraseTextNode = item.getFlightsPhrasePart().getFlightsPhraseTextNode();
            if (flightsPhraseTextNode != null) {
                arrayList.add(new AbstractC9226a.c(flightsPhraseTextNode));
            }
            FlightsPhraseLinkNode flightsPhraseLinkNode = item.getFlightsPhrasePart().getFlightsPhraseLinkNode();
            if (flightsPhraseLinkNode != null) {
                arrayList.add(new AbstractC9226a.b(flightsPhraseLinkNode));
            }
            FlightsPhraseDialogNode flightsPhraseDialogNode = item.getFlightsPhrasePart().getFlightsPhraseDialogNode();
            if (flightsPhraseDialogNode != null) {
                arrayList.add(new AbstractC9226a.a(flightsPhraseDialogNode));
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: n */
    public static final List<Triple<String, AbstractC9226a, Boolean>> m36272n(List<Triple<String, AbstractC9226a, Boolean>> list, String str, AbstractC9226a abstractC9226a) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        int i15 = 0;
        boolean z14 = false;
        while (i14 < str.length()) {
            char cCharAt = str.charAt(i14);
            int i16 = i15 + 1;
            if (i15 == str.length() - 1) {
                z14 = true;
            }
            if (CharsKt.m130183b(cCharAt)) {
                if (!arrayList.isEmpty()) {
                    list.add(new Triple<>(CollectionsKt.m123302E0(arrayList, "", null, null, 0, null, null, 62, null), abstractC9226a, Boolean.valueOf(z14)));
                    arrayList = new ArrayList();
                }
                list.add(new Triple<>(" ", abstractC9226a, Boolean.valueOf(z14)));
            } else {
                arrayList.add(Character.valueOf(cCharAt));
                if (str.length() - 1 == i15) {
                    list.add(new Triple<>(CollectionsKt.m123302E0(arrayList, "", null, null, 0, null, null, 62, null), abstractC9226a, Boolean.valueOf(z14)));
                    arrayList = new ArrayList();
                }
            }
            i14++;
            i15 = i16;
        }
        return list;
    }

    /* renamed from: o */
    public static final List<Triple<String, AbstractC9226a, Boolean>> m36273o(List<? extends AbstractC9226a> list) {
        List<Triple<String, AbstractC9226a, Boolean>> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList = m36274p((AbstractC9226a) it.next(), arrayList);
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final List<Triple<String, AbstractC9226a, Boolean>> m36274p(AbstractC9226a abstractC9226a, List<Triple<String, AbstractC9226a, Boolean>> list) {
        if (abstractC9226a instanceof AbstractC9226a.c) {
            return m36272n(list, ((AbstractC9226a.c) abstractC9226a).getData().getText(), abstractC9226a);
        }
        if (abstractC9226a instanceof AbstractC9226a.b) {
            return m36272n(list, ((AbstractC9226a.b) abstractC9226a).getData().getText(), abstractC9226a);
        }
        if (abstractC9226a instanceof AbstractC9226a.a) {
            return m36272n(list, ((AbstractC9226a.a) abstractC9226a).getData().getText(), abstractC9226a);
        }
        throw new NoWhenBranchMatchedException();
    }
}
