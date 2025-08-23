package qw2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bv2.C7057b;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import cu2.C20689a;
import da0.TripsUINoteSheetContent;
import da0.TripsUISaveNotePrimer;
import da0.TripsUITextAreaInputField;
import en0.AddToItinerarySelected;
import en0.Event;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import ge.EgdsTextAreaInputField;
import i50.TripsUIMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import md0.GraphQLPairInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import ot2.C58349o;
import p307i2.C33529t;
import p415lq.UIGraphicFragment;
import qo0.NoteTextFieldSelected;
import rz2.C66903q;
import sb3.EGDSTextAreaValidation;
import t50.TripsUIButton;
import tv2.AbstractC74249l0;
import tv2.C74238g;
import tv2.C74247k0;
import tv2.C74265t0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import vp0.UpdateNoteSelected;
import vu2.InterfaceC78415a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xt2.C83973c;

/* compiled from: TripsUINoteSheetContent.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\n\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001at\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152+\u0010\u001e\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00020\u0005H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010'\u001a\u00020&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010*\u001a\u00020)*\u00020%H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\u00020,*\u00020%H\u0002¢\u0006\u0004\b-\u0010.\"\u001a\u00102\u001a\u0004\u0018\u00010\u000e*\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\"\u001a\u00106\u001a\u0004\u0018\u00010\u000e*\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0018\u00106\u001a\u00020\u000e*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0018\u0010<\u001a\u000209*\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010?\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>\"\u001a\u0010B\u001a\u0004\u0018\u00010%*\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0018\u0010D\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010>\"\u0018\u0010F\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010>¨\u0006I²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010G\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010H\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lda0/n;", "tripsUINotesContent", "", "z", "(Lda0/n;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "", "isSubmitEnabled", "Lvj0/d;", "egSignalProvider", "S", "(Lkotlin/jvm/functions/Function1;Lvj0/d;Lda0/n;Landroidx/compose/runtime/a;I)V", "Lda0/h0;", "textAreaInputField", "", "note", "Lkotlin/Function2;", "onValueChange", "q", "(Lda0/h0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "submitButtonEnabled", "Ln0/i1;", "Lge/c0;", "selectedDate", "selectedTime", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "w", "(Lda0/n;ZLjava/lang/String;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lda0/n$b;", "card", "o", "(Lda0/n$b;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "Len0/a;", "V", "(Lk50/c;)Len0/a;", "Lvp0/b;", "X", "(Lk50/c;)Lvp0/b;", "Lqo0/b;", "W", "(Lk50/c;)Lqo0/b;", "Lda0/n$c;", "R", "(Lda0/n$c;)Ljava/lang/String;", "value", "Lda0/n$d;", "O", "(Lda0/n$d;)Ljava/lang/String;", "primary", "N", "(Lda0/n$b;)Ljava/lang/String;", "Lda0/f0;", "P", "(Lda0/n$d;)Lda0/f0;", "primer", "M", "(Lda0/n;)Ljava/lang/String;", "noteKey", "K", "(Lda0/n$d;)Lk50/c;", "clickstreamAnalytics", "L", "dateKey", "Q", "timeKey", "submitEnabled", "noteValidationMessage", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw2.m0 */
/* loaded from: classes2.dex */
public final class C63304m0 {
    /* renamed from: A */
    public static final Unit m196802A(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m196803B(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m196811J(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m196804C(InterfaceC53449i1 interfaceC53449i1, EgdsBasicOption egdsBasicOption) {
        interfaceC53449i1.setValue(egdsBasicOption);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m196805D(InterfaceC53449i1 interfaceC53449i1, EgdsBasicOption egdsBasicOption) {
        interfaceC53449i1.setValue(egdsBasicOption);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m196806E(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String input, String errorMessage) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        m196809H(interfaceC53449i1, input);
        m196811J(interfaceC53449i12, StringsKt.m130339n0(errorMessage) && !StringsKt.m130339n0(input));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m196807F(TripsUINoteSheetContent tripsUINoteSheetContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196851z(tripsUINoteSheetContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final String m196808G(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: H */
    public static final void m196809H(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: I */
    public static final boolean m196810I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final void m196811J(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public static final TripsUIClickstreamAnalytics m196812K(TripsUINoteSheetContent.SubmitButton submitButton) {
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = submitButton.getTripsUINoteSheetSubmitButton().getButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: L */
    public static final String m196813L(TripsUINoteSheetContent tripsUINoteSheetContent) {
        String egdsElementId = tripsUINoteSheetContent.getDate().getEgdsBasicSelect().getEgdsElementId();
        return egdsElementId == null ? "dateKey" : egdsElementId;
    }

    /* renamed from: M */
    public static final String m196814M(TripsUINoteSheetContent tripsUINoteSheetContent) {
        String egdsElementId = tripsUINoteSheetContent.getNote().getTripsUITextAreaInputField().getTextArea().getEgdsTextAreaInputField().getEgdsElementId();
        return egdsElementId == null ? "noteKey" : egdsElementId;
    }

    /* renamed from: N */
    public static final String m196815N(TripsUINoteSheetContent.Disclaimer disclaimer) {
        return disclaimer.getTripsUIMessagingCard().getPrimary();
    }

    /* renamed from: O */
    public static final String m196816O(TripsUINoteSheetContent.SubmitButton submitButton) {
        return submitButton.getTripsUINoteSheetSubmitButton().getButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: P */
    public static final TripsUISaveNotePrimer m196817P(TripsUINoteSheetContent.SubmitButton submitButton) {
        return submitButton.getTripsUINoteSheetSubmitButton().getPrimer().getTripsUISaveNotePrimer();
    }

    /* renamed from: Q */
    public static final String m196818Q(TripsUINoteSheetContent tripsUINoteSheetContent) {
        String egdsElementId = tripsUINoteSheetContent.getTime().getEgdsBasicSelect().getEgdsElementId();
        return egdsElementId == null ? "timeKey" : egdsElementId;
    }

    /* renamed from: R */
    public static final String m196819R(TripsUINoteSheetContent.Note note) {
        return note.getTripsUITextAreaInputField().getTextArea().getEgdsTextAreaInputField().getValue();
    }

    /* renamed from: S */
    public static final void m196820S(final Function1<? super Boolean, Unit> function1, final InterfaceC77835d interfaceC77835d, final TripsUINoteSheetContent tripsUINoteSheetContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(330495520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tripsUINoteSheetContent) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(330495520, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.handleSignals (TripsUINoteSheetContent.kt:164)");
            }
            KClass[] kClassArr = {Reflection.m123839c(C74273y.class)};
            interfaceC3048aMo12172C.mo12271u(2045688228);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUINoteSheetContent) | ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qw2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196821T(function1, tripsUINoteSheetContent, interfaceC77835d, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63304m0.m196822U(function1, interfaceC77835d, tripsUINoteSheetContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m196821T(Function1 function1, TripsUINoteSheetContent tripsUINoteSheetContent, InterfaceC77835d interfaceC77835d, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getPayload() instanceof InterfaceC74271w0.c) {
            function1.invoke(Boolean.FALSE);
        }
        if (signal.getPayload() instanceof InterfaceC74271w0.a) {
            function1.invoke(Boolean.TRUE);
        }
        if (signal.getPayload() instanceof InterfaceC74271w0.b) {
            function1.invoke(Boolean.TRUE);
            interfaceC77835d.publish(new C74247k0(C74265t0.m234031a(tripsUINoteSheetContent.getSubmitButton().getTripsUINoteSheetSubmitButton().getErrorToast().getTripsUIToast())));
        }
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m196822U(Function1 function1, InterfaceC77835d interfaceC77835d, TripsUINoteSheetContent tripsUINoteSheetContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196820S(function1, interfaceC77835d, tripsUINoteSheetContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final AddToItinerarySelected m196823V(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new AddToItinerarySelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: W */
    public static final NoteTextFieldSelected m196824W(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new NoteTextFieldSelected(new qo0.Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: X */
    public static final UpdateNoteSelected m196825X(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new UpdateNoteSelected(new vp0.Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: o */
    public static final void m196840o(final TripsUINoteSheetContent.Disclaimer disclaimer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1871725442);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1871725442, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.DisclaimerCardContent (TripsUINoteSheetContent.kt:293)");
            }
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            float fM48112A5 = c18518c.m48112A5(interfaceC3048aMo12172C, i16);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.e eVarM7435p = c2008g.m7435p(fM48112A5, companion.m12808k());
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6777c(companion2, C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(c18518c.m48511z(interfaceC3048aMo12172C, i16))), "TripsNoteDisclaimerCard");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            TripsUIMessagingCard.Icon icon = disclaimer.getTripsUIMessagingCard().getIcon();
            UIGraphicFragment uIGraphicFragment = icon != null ? icon.getUIGraphicFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1793929081);
            if (uIGraphicFragment != null) {
                C58349o.m182600k(C2043r1.m7587v(C1998d1.m7352o(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), c18518c.m48215N4(interfaceC3048aMo12172C, i16)), false, uIGraphicFragment, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(m196815N(disclaimer), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), c18518c.m48120B5(interfaceC3048aMo12172C, i16), 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 27648, 32);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63304m0.m196841p(disclaimer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m196841p(TripsUINoteSheetContent.Disclaimer disclaimer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196840o(disclaimer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m196842q(final TripsUITextAreaInputField tripsUITextAreaInputField, final String str, final Function2<? super String, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(355621885);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUITextAreaInputField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(355621885, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.EditNotesTextArea (TripsUINoteSheetContent.kt:191)");
            }
            interfaceC3048aMo12172C.mo12271u(-36811429);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String label = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().getLabel();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsNote_NameInput");
            interfaceC3048aMo12172C.mo12271u(-36802003);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUITextAreaInputField) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: qw2.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196845t(tripsUITextAreaInputField, tracking, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12936a = C3107c.m12936a(modifierM15206a, (Function1) objMo12199O2);
            String placeholder = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().getPlaceholder();
            Boolean required = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().getRequired();
            boolean zBooleanValue = required != null ? required.booleanValue() : true;
            Integer minRows = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().getMinRows();
            int iIntValue = minRows != null ? minRows.intValue() : 4;
            Integer maxRows = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().getMaxRows();
            int iIntValue2 = maxRows != null ? maxRows.intValue() : 6;
            String strM196843r = m196843r(interfaceC53449i1);
            EGDSTextAreaValidation eGDSTextAreaValidationM60621a = C20689a.m60621a(tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().m87594l());
            Integer numValueOf = Integer.valueOf(iIntValue2);
            interfaceC3048aMo12172C.mo12271u(-36767958);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tripsUITextAreaInputField);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qw2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196846u(tripsUITextAreaInputField, function2, interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75355b.m236223b(label, modifierM12936a, str, placeholder, strM196843r, eGDSTextAreaValidationM60621a, false, false, zBooleanValue, numValueOf, iIntValue, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, ((i15 << 3) & 896) | (EGDSTextAreaValidation.f272800f << 15), 0, 2240);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63304m0.m196847v(tripsUITextAreaInputField, str, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final String m196843r(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s */
    public static final void m196844s(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: t */
    public static final Unit m196845t(TripsUITextAreaInputField tripsUITextAreaInputField, InterfaceC74590v interfaceC74590v, InterfaceC3114f0 focusState) {
        TripsUITextAreaInputField.ClickstreamAnalytics clickstreamAnalytics;
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        if (focusState.mo12972a() && (clickstreamAnalytics = tripsUITextAreaInputField.getClickstreamAnalytics()) != null) {
            interfaceC74590v.track(m196824W(clickstreamAnalytics.getTripsUIClickstreamAnalytics()), clickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m196846u(TripsUITextAreaInputField tripsUITextAreaInputField, Function2 function2, InterfaceC53449i1 interfaceC53449i1, String input) {
        Object next;
        Intrinsics.checkNotNullParameter(input, "input");
        List<EgdsTextAreaInputField.Validation> listM87594l = tripsUITextAreaInputField.getTextArea().getEgdsTextAreaInputField().m87594l();
        if (listM87594l == null) {
            listM87594l = C41063f.m123527n();
        }
        List<EgdsTextAreaInputField.Validation> list = listM87594l;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C20689a.m60622b((EgdsTextAreaInputField.Validation) it.next(), input));
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
            if (!StringsKt.m130339n0((String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            str = "";
        }
        m196844s(interfaceC53449i1, str);
        function2.invoke(input, m196843r(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m196847v(TripsUITextAreaInputField tripsUITextAreaInputField, String str, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196842q(tripsUITextAreaInputField, str, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m196848w(final TripsUINoteSheetContent tripsUINoteSheetContent, final boolean z14, final String str, InterfaceC53449i1<EgdsBasicOption> interfaceC53449i1, InterfaceC53449i1<EgdsBasicOption> interfaceC53449i12, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        InterfaceC53449i1<EgdsBasicOption> interfaceC53449i13;
        InterfaceC53449i1<EgdsBasicOption> interfaceC53449i14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1669475779);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUINoteSheetContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        } else {
            z15 = z14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            interfaceC53449i13 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i13) ? 2048 : 1024;
        } else {
            interfaceC53449i13 = interfaceC53449i1;
        }
        if ((i14 & 24576) == 0) {
            interfaceC53449i14 = interfaceC53449i12;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            interfaceC53449i14 = interfaceC53449i12;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1669475779, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.NoteSubmitButton (TripsUINoteSheetContent.kt:237)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new GraphQLPairInput(m196814M(tripsUINoteSheetContent), str));
            EgdsBasicOption value = interfaceC53449i13.getValue();
            if (value != null) {
                arrayList.add(new GraphQLPairInput(m196813L(tripsUINoteSheetContent), value.getValue()));
            }
            EgdsBasicOption value2 = interfaceC53449i14.getValue();
            if (value2 != null) {
                arrayList.add(new GraphQLPairInput(m196818Q(tripsUINoteSheetContent), value2.getValue()));
            }
            final InterfaceC78415a interfaceC78415aM30108a = C7057b.m30108a(m196817P(tripsUINoteSheetContent.getSubmitButton()), "TRIPS_NOTE", arrayList, function1, interfaceC3048aMo12172C, ((i15 >> 6) & 7168) | 48);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), 0.0f, 1, null), "submitButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), null, m196816O(tripsUINoteSheetContent.getSubmitButton()), false, z15, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(971145911);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUINoteSheetContent) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM30108a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qw2.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63304m0.m196849x(tripsUINoteSheetContent, interfaceC78415aM30108a, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53449i1<EgdsBasicOption> interfaceC53449i15 = interfaceC53449i13;
            final InterfaceC53449i1<EgdsBasicOption> interfaceC53449i16 = interfaceC53449i14;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63304m0.m196850y(tripsUINoteSheetContent, z14, str, interfaceC53449i15, interfaceC53449i16, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m196849x(TripsUINoteSheetContent tripsUINoteSheetContent, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v) {
        com.p063eg.clickstream.Event eventM196823V;
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM196812K = m196812K(tripsUINoteSheetContent.getSubmitButton());
        if (tripsUIClickstreamAnalyticsM196812K != null) {
            if (m196817P(tripsUINoteSheetContent.getSubmitButton()).getNoteId() == null || (eventM196823V = m196825X(tripsUIClickstreamAnalyticsM196812K)) == null) {
                eventM196823V = m196823V(tripsUIClickstreamAnalyticsM196812K);
            }
            interfaceC74590v.track(eventM196823V, tripsUIClickstreamAnalyticsM196812K.getPayload());
        }
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m196850y(TripsUINoteSheetContent tripsUINoteSheetContent, boolean z14, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196848w(tripsUINoteSheetContent, z14, str, interfaceC53449i1, interfaceC53449i12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m196851z(@NotNull TripsUINoteSheetContent tripsUINoteSheetContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        Object next2;
        final TripsUINoteSheetContent tripsUINotesContent = tripsUINoteSheetContent;
        Intrinsics.checkNotNullParameter(tripsUINotesContent, "tripsUINotesContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(572924827);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUINotesContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(572924827, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsUINoteSheetContent (TripsUINoteSheetContent.kt:74)");
            }
            interfaceC3048aMo12172C.mo12271u(-395672193);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Iterator<T> it = tripsUINotesContent.getDate().getEgdsBasicSelect().m88343g().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    EgdsBasicOption egdsBasicOption = ((EgdsBasicSelect.Option) next2).getEgdsBasicOption();
                    if (egdsBasicOption != null ? Intrinsics.m123810e(egdsBasicOption.getSelected(), Boolean.TRUE) : false) {
                        break;
                    }
                }
                EgdsBasicSelect.Option option = (EgdsBasicSelect.Option) next2;
                objMo12199O = C53513x2.m167685f(option != null ? option.getEgdsBasicOption() : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-395665057);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Iterator<T> it4 = tripsUINotesContent.getTime().getEgdsBasicSelect().m88343g().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    EgdsBasicOption egdsBasicOption2 = ((EgdsBasicSelect.Option) next).getEgdsBasicOption();
                    if (egdsBasicOption2 != null ? Intrinsics.m123810e(egdsBasicOption2.getSelected(), Boolean.TRUE) : false) {
                        break;
                    }
                }
                EgdsBasicSelect.Option option2 = (EgdsBasicSelect.Option) next;
                objMo12199O2 = C53513x2.m167685f(option2 != null ? option2.getEgdsBasicOption() : null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-395658306);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion.m12453a()) {
                String strM196819R = m196819R(tripsUINotesContent.getNote());
                if (strM196819R == null) {
                    strM196819R = "";
                }
                objMo12199O3 = C53513x2.m167685f(strM196819R, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-395655203);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                String strM196819R2 = m196819R(tripsUINotesContent.getNote());
                objMo12199O4 = C53513x2.m167685f(Boolean.valueOf(strM196819R2 != null && (StringsKt.m130339n0(strM196819R2) ^ true)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-395648528);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: qw2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196802A(interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-395643329);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new Function1() { // from class: qw2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196803B(interfaceC53449i14, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            m196820S((Function1) objMo12199O6, interfaceC77835d, tripsUINotesContent, interfaceC3048aMo12172C, ((i15 << 6) & 896) | 6);
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM6667f, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), "TripsUINoteSheetContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1994243421);
            EgdsBasicSelect egdsBasicSelect = tripsUINoteSheetContent.getDate().getEgdsBasicSelect();
            int i17 = C18515R.drawable.icon__today;
            interfaceC3048aMo12172C.mo12271u(1591453501);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = new Function1() { // from class: qw2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196804C(interfaceC53449i1, (EgdsBasicOption) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83973c.m264299c(egdsBasicSelect, i17, "TripsUINotesContentDateSelector", (Function1) objMo12199O7, interfaceC3048aMo12172C, 3456);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1994232088);
            EgdsBasicSelect egdsBasicSelect2 = tripsUINoteSheetContent.getTime().getEgdsBasicSelect();
            int i18 = C18515R.drawable.icon__access_time;
            interfaceC3048aMo12172C.mo12271u(1591465020);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = new Function1() { // from class: qw2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63304m0.m196805D(interfaceC53449i12, (EgdsBasicOption) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            interfaceC3048aMo12172C.mo12262r();
            C83973c.m264299c(egdsBasicSelect2, i18, "TripsUINotesContentTimeSelector", (Function1) objMo12199O8, interfaceC3048aMo12172C, 3456);
            interfaceC3048aMo12172C.mo12262r();
            TripsUITextAreaInputField tripsUITextAreaInputField = tripsUINoteSheetContent.getNote().getTripsUITextAreaInputField();
            String strM196808G = m196808G(interfaceC53449i13);
            interfaceC3048aMo12172C.mo12271u(-1994220068);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O9 == companion.m12453a()) {
                objMo12199O9 = new Function2() { // from class: qw2.g0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C63304m0.m196806E(interfaceC53449i13, interfaceC53449i14, (String) obj, (String) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            m196842q(tripsUITextAreaInputField, strM196808G, (Function2) objMo12199O9, interfaceC3048aMo12172C, 384);
            tripsUINotesContent = tripsUINoteSheetContent;
            m196848w(tripsUINotesContent, m196810I(interfaceC53449i14), m196808G(interfaceC53449i13), interfaceC53449i1, interfaceC53449i12, function1, interfaceC3048aMo12172C, (i15 & 14) | 27648);
            TripsUINoteSheetContent.Disclaimer disclaimer = tripsUINotesContent.getDisclaimer();
            interfaceC3048aMo12172C.mo12271u(-1994207950);
            if (disclaimer != null) {
                m196840o(disclaimer, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63304m0.m196807F(tripsUINotesContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
