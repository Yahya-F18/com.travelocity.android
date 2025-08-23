package np1;

import a03.C0083j;
import android.content.res.Resources;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateInitiatedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.C37256n;
import jm1.C37281v0;
import jm1.C37287x0;
import jm1.C37288x1;
import jm1.EnumC37258n1;
import jm1.UpdateSignalPayload;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.SmartFormDataInput;
import md0.SmartFormUserFieldInput;
import md0.SmartFormUserInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p212ek.SmartFormMutation;
import p212ek.SmartFormQuery;
import p268gk.SmartFormSection;
import pp1.C60777c;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;

/* compiled from: SmartFormCollapsibleViewModel.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0003J1\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017JU\u0010&\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00112\u0006\u0010%\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-JI\u00103\u001a\u00020\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00112\n\b\u0002\u00101\u001a\u0004\u0018\u0001002\u0006\u0010 \u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b3\u00104JE\u00107\u001a\u00020\r2\u0006\u00106\u001a\u0002052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u00102\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0011H\u0002¢\u0006\u0004\b7\u00108J/\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0011092\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0011H\u0002¢\u0006\u0004\b:\u0010;R,\u0010?\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0011090<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R/\u0010E\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0011090@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR/\u0010T\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR/\u0010W\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0011\u0012\u0004\u0012\u00020\r0O8\u0006¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bV\u0010SR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010>R\"\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010B\u001a\u0004\b\\\u0010DR$\u0010d\u001a\u0004\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010k\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR5\u0010q\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001109\u0012\u0004\u0012\u00020\r0l8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p¨\u0006r"}, m122960d2 = {"Lnp1/f;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "bookingIdentifier", "", "L3", "(Ljava/lang/String;)Z", "s3", "()Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "", "M3", "(Landroid/content/res/Resources;)V", "N3", "", "Lgk/q1$a;", "elements", "Lgk/q1$b;", "heading", "B3", "(Ljava/util/List;Landroid/content/res/Resources;Lgk/q1$b;)V", "Lmd0/u40;", "contextInput", "sessionId", "La03/j;", "viewModel", "Lvj0/d;", "signalProvider", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Ltz2/u;", "telemetryProvider", "Lek/b$d;", "shareableInputIdList", "sessionToken", "J3", "(Lmd0/u40;Ljava/lang/String;La03/j;Lvj0/d;Lmd0/xx1;Ltz2/u;Ljava/util/List;Ljava/lang/String;)V", "logger", "D3", "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;)V", "Lmd0/zf3;", "v3", "()Lmd0/zf3;", "Luz2/b;", "errors", "", "throwable", "checkoutSessionID", "F3", "(Ljava/util/List;Ljava/lang/Throwable;Lmd0/xx1;Ljava/lang/String;Lvj0/d;Ltz2/u;)V", "Lek/a$b;", "result", "H3", "(Lek/a$b;Lvj0/d;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;)V", "", "E3", "(Ljava/util/List;)Ljava/util/Map;", "Law3/e0;", "d", "Law3/e0;", "_inputValueMapState", "Law3/s0;", "e", "Law3/s0;", "u3", "()Law3/s0;", "inputValueMapState", "", PhoneLaunchActivity.TAG, "J", "moduleUpdateStartTime", "g", "Ljava/lang/String;", "smartFormBookingIdentifierId", "h", "bookingIdentifierId", "Lkotlin/Function2;", "i", "Lkotlin/jvm/functions/Function2;", "t3", "()Lkotlin/jvm/functions/Function2;", "getOnlyCountryCodeValue", "j", "A3", "updateMapOnValueChange", "Lnp1/g;", "k", "_uiState", "l", "y3", "uiStateFlow", "m", "Lgk/q1$b;", "x3", "()Lgk/q1$b;", "setSmartFormHeading$checkout_productionRelease", "(Lgk/q1$b;)V", "smartFormHeading", "n", "Z", "C3", "()Z", "I3", "(Z)V", "isFirstInteraction", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "z3", "()Lkotlin/jvm/functions/Function1;", "updateMapOnMultipleValuesChange", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: np1.f */
/* loaded from: classes18.dex */
public final class C55832f extends AbstractC4086d1 {

    /* renamed from: p */
    public static final int f221418p = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, List<String>>> _inputValueMapState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, List<String>>> inputValueMapState;

    /* renamed from: f, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: g, reason: from kotlin metadata */
    public String smartFormBookingIdentifierId;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String bookingIdentifierId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function2<List<SmartFormSection.Element>, String, String> getOnlyCountryCodeValue;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, List<String>, Unit> updateMapOnValueChange;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SmartFormLowScrollModuleState> _uiState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<SmartFormLowScrollModuleState> uiStateFlow;

    /* renamed from: m, reason: from kotlin metadata */
    public SmartFormSection.SmartFormHeading smartFormHeading;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isFirstInteraction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Function1<Map<String, ? extends List<String>>, Unit> updateMapOnMultipleValuesChange;

    public C55832f() {
        InterfaceC5597e0<Map<String, List<String>>> interfaceC5597e0M25784a = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueMapState = interfaceC5597e0M25784a;
        this.inputValueMapState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.bookingIdentifierId = "Uninitialized";
        this.getOnlyCountryCodeValue = new Function2() { // from class: np1.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C55832f.m174106w3((List) obj, (String) obj2);
            }
        };
        this.updateMapOnValueChange = new Function2() { // from class: np1.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C55832f.m174101P3(this.f221416d, (String) obj, (List) obj2);
            }
        };
        InterfaceC5597e0<SmartFormLowScrollModuleState> interfaceC5597e0M25784a2 = C5629u0.m25784a(null);
        this._uiState = interfaceC5597e0M25784a2;
        this.uiStateFlow = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.isFirstInteraction = true;
        this.updateMapOnMultipleValuesChange = new Function1() { // from class: np1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55832f.m174100O3(this.f221417d, (Map) obj);
            }
        };
    }

    /* renamed from: G3 */
    public static /* synthetic */ void m174098G3(C55832f c55832f, List list, Throwable th4, xx1 xx1Var, String str, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c55832f.m174112F3(list, th4, xx1Var, str, interfaceC77835d, interfaceC74589u);
    }

    /* renamed from: K3 */
    public static final Unit m174099K3(C55832f c55832f, xx1 xx1Var, String str, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, List list, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c == null) {
                listM240754c = C41063f.m123527n();
            }
            c55832f.m174112F3(listM240754c, error.getThrowable(), xx1Var, str, interfaceC77835d, interfaceC74589u);
        } else if (result instanceof AbstractC76863d.Success) {
            c55832f.m174113H3((SmartFormMutation.Data) ((AbstractC76863d.Success) result).mo240752a(), interfaceC77835d, interfaceC74589u, str, xx1Var, list);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: O3 */
    public static final Unit m174100O3(C55832f c55832f, Map updatedValuesMap) {
        Object obj;
        Intrinsics.checkNotNullParameter(updatedValuesMap, "updatedValuesMap");
        Map mapM123589B = C41077t.m123589B(c55832f._inputValueMapState.getValue());
        for (Map.Entry entry : updatedValuesMap.entrySet()) {
            if (c55832f.inputValueMapState.getValue().isEmpty()) {
                mapM123589B.put(entry.getKey(), entry.getValue());
            } else {
                Iterator<T> it = c55832f.inputValueMapState.getValue().entrySet().iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt.m130301U((CharSequence) ((Map.Entry) next).getKey(), (CharSequence) entry.getKey(), false, 2, null)) {
                        obj = next;
                        break;
                    }
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (entry2 != null) {
                    mapM123589B.put(entry2.getKey(), entry.getValue());
                }
            }
        }
        c55832f._inputValueMapState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: P3 */
    public static final Unit m174101P3(C55832f c55832f, String inputId, List values) {
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        Intrinsics.checkNotNullParameter(values, "values");
        Map<String, List<String>> mapM123589B = C41077t.m123589B(c55832f._inputValueMapState.getValue());
        mapM123589B.put(inputId, values);
        c55832f._inputValueMapState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: w3 */
    public static final String m174106w3(List sectionElements, String inputString) {
        Intrinsics.checkNotNullParameter(sectionElements, "sectionElements");
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        String strM189814c = C60777c.m189814c(C60777c.m189813b(sectionElements), inputString);
        return strM189814c == null ? "" : strM189814c;
    }

    @NotNull
    /* renamed from: A3 */
    public final Function2<String, List<String>, Unit> m174107A3() {
        return this.updateMapOnValueChange;
    }

    /* renamed from: B3 */
    public final void m174108B3(List<SmartFormSection.Element> elements, @NotNull Resources resources, SmartFormSection.SmartFormHeading heading) throws Resources.NotFoundException {
        Object next;
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (elements != null) {
            this.smartFormHeading = heading;
            Iterator<T> it = elements.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((SmartFormSection.Element) next).getSmartFormPrefillSelection() != null) {
                        break;
                    }
                }
            }
            this._uiState.mo25601h(C60777c.m189820i((SmartFormSection.Element) next, resources, elements));
        }
    }

    /* renamed from: C3, reason: from getter */
    public final boolean getIsFirstInteraction() {
        return this.isFirstInteraction;
    }

    /* renamed from: D3 */
    public final void m174110D3(InterfaceC74589u logger, String sessionId, xx1 lineOfBusiness) {
        C37256n.f143137a.m111428d(logger, new ModuleUpdateInitiatedEvent("smartform_collapsible", null, null, sessionId, lineOfBusiness, null, null, 102, null));
    }

    /* renamed from: E3 */
    public final Map<String, List<String>> m174111E3(List<SmartFormQuery.ShareableInputId> shareableInputIdList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SmartFormQuery.ShareableInputId shareableInputId : shareableInputIdList) {
            List<String> list = this._inputValueMapState.getValue().get(shareableInputId.getInternalInputId());
            if (list != null) {
                linkedHashMap.put(shareableInputId.getExternalKey(), list);
            }
        }
        return linkedHashMap;
    }

    /* renamed from: F3 */
    public final void m174112F3(List<EGError> errors, Throwable throwable, xx1 lineOfBusiness, String checkoutSessionID, InterfaceC77835d signalProvider, InterfaceC74589u telemetryProvider) {
        String message;
        C37256n c37256n = C37256n.f143137a;
        List<EGError> list = errors;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EGError) it.next()).getMessage());
        }
        if (throwable == null || (message = throwable.getMessage()) == null) {
            message = "unknown_error";
        }
        c37256n.m111427b(telemetryProvider, new ModuleUpdateFailureEvent("smartform_collapsible", null, null, checkoutSessionID, lineOfBusiness, arrayList, message, null, 134, null), throwable);
        EnumC37258n1 enumC37258n1 = EnumC37258n1.f143139d;
        EGError eGError = (EGError) CollectionsKt.firstOrNull(errors);
        signalProvider.publish(new C37281v0("smartform_collapsible", new UpdateSignalPayload(null, enumC37258n1, eGError != null ? eGError.getMessage() : null, throwable, null, this.bookingIdentifierId, 17, null)));
    }

    /* renamed from: H3 */
    public final void m174113H3(SmartFormMutation.Data result, InterfaceC77835d signalProvider, InterfaceC74589u telemetryProvider, String checkoutSessionID, xx1 lineOfBusiness, List<SmartFormQuery.ShareableInputId> shareableInputIdList) {
        if (result.getSmartForm().getUpdateFormData().getSuccess()) {
            C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("smartform_collapsible", null, null, checkoutSessionID, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 70, null));
            signalProvider.publish(new C37287x0("smartform_collapsible", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, m174111E3(shareableInputIdList), this.bookingIdentifierId, 13, null)));
        } else {
            m174098G3(this, C41062e.m123518e(new EGError("Smart form Mutation response is false", C41063f.m123527n(), C41077t.m123590j())), null, lineOfBusiness, checkoutSessionID, signalProvider, telemetryProvider, 2, null);
        }
    }

    /* renamed from: I3 */
    public final void m174114I3(boolean z14) {
        this.isFirstInteraction = z14;
    }

    /* renamed from: J3 */
    public final void m174115J3(@NotNull ContextInput contextInput, @NotNull String sessionId, @NotNull C0083j viewModel, @NotNull final InterfaceC77835d signalProvider, @NotNull final xx1 lineOfBusiness, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final List<SmartFormQuery.ShareableInputId> shareableInputIdList, @NotNull String sessionToken) {
        final String sessionId2 = sessionId;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(shareableInputIdList, "shareableInputIdList");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        if (Intrinsics.m123810e(this.smartFormBookingIdentifierId, this.bookingIdentifierId)) {
            C37256n.f143137a.m111428d(telemetryProvider, new BreadCrumbLogEvent("smartform_collapsible", "multiple_booking_flow_with_same_bookingIdentifier", null, sessionId, lineOfBusiness, C41076s.m123584f(new Pair("submitSmartForm", this.bookingIdentifierId)), 4, null));
            return;
        }
        this.smartFormBookingIdentifierId = this.bookingIdentifierId;
        this.moduleUpdateStartTime = System.currentTimeMillis();
        m174110D3(telemetryProvider, sessionId2, lineOfBusiness);
        C37288x1.m111477a(signalProvider, "smartform_collapsible", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, null, this.bookingIdentifierId, 29, null));
        String strM189817f = C60777c.m189817f(this.inputValueMapState.getValue(), "contact:phone:country_code");
        if (strM189817f == null || strM189817f.length() == 0) {
            C37256n c37256n = C37256n.f143137a;
            String strM189817f2 = C60777c.m189817f(this.inputValueMapState.getValue(), "contact:phone:country_code");
            if (strM189817f2 == null) {
                strM189817f2 = "";
            }
            sessionId2 = sessionId;
            c37256n.m111428d(telemetryProvider, new BreadCrumbLogEvent("smartform_collapsible", "smartform_country_code_empty", null, sessionId, lineOfBusiness, C41076s.m123584f(TuplesKt.m122991a("contact:phone:country_code", strM189817f2)), 4, null));
        }
        C0083j.m233s3(viewModel, new SmartFormMutation(contextInput, sessionId2, m174122v3(), AbstractC46506w0.INSTANCE.m146519c(sessionToken)), null, new Function1() { // from class: np1.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55832f.m174099K3(this.f221410d, lineOfBusiness, sessionId2, signalProvider, telemetryProvider, shareableInputIdList, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: L3 */
    public final boolean m174116L3(@NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (Intrinsics.m123810e(this.bookingIdentifierId, bookingIdentifier)) {
            return false;
        }
        this.bookingIdentifierId = bookingIdentifier;
        return true;
    }

    /* renamed from: M3 */
    public final void m174117M3(@NotNull Resources resources) throws Resources.NotFoundException {
        SmartFormLowScrollModuleState smartFormLowScrollModuleStateM174126b;
        String string;
        Intrinsics.checkNotNullParameter(resources, "resources");
        InterfaceC5597e0<SmartFormLowScrollModuleState> interfaceC5597e0 = this._uiState;
        SmartFormLowScrollModuleState value = interfaceC5597e0.getValue();
        if (value != null) {
            SmartFormLowScrollModuleState value2 = this._uiState.getValue();
            if (value2 == null || (string = value2.getErrorMessage()) == null) {
                string = resources.getString(C9031R.string.smartform_collapsible_fullsheet_guest_user_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            smartFormLowScrollModuleStateM174126b = SmartFormLowScrollModuleState.m174126b(value, 0, null, null, string, Integer.valueOf(C18515R.drawable.icon__error), 7, null);
        } else {
            smartFormLowScrollModuleStateM174126b = null;
        }
        interfaceC5597e0.mo25601h(smartFormLowScrollModuleStateM174126b);
    }

    /* renamed from: N3 */
    public final void m174118N3() {
        this._uiState.mo25601h(new SmartFormLowScrollModuleState(C18376R.drawable.icon__person, C60777c.m189816e(this.inputValueMapState.getValue(), null, 2, null), null, null, Integer.valueOf(C18515R.drawable.icon__check_circle), 12, null));
    }

    @NotNull
    /* renamed from: s3, reason: from getter */
    public final String getBookingIdentifierId() {
        return this.bookingIdentifierId;
    }

    @NotNull
    /* renamed from: t3 */
    public final Function2<List<SmartFormSection.Element>, String, String> m174120t3() {
        return this.getOnlyCountryCodeValue;
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<Map<String, List<String>>> m174121u3() {
        return this.inputValueMapState;
    }

    /* renamed from: v3 */
    public final SmartFormDataInput m174122v3() {
        List<String> value;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this._inputValueMapState.getValue().entrySet()) {
            if (StringsKt.m130301U(entry.getKey(), "contact:phone:country_code", false, 2, null)) {
                List<String> value2 = entry.getValue();
                value = new ArrayList<>(C41064g.m123540y(value2, 10));
                Iterator<T> it = value2.iterator();
                while (it.hasNext()) {
                    value.add(C60777c.m189819h((String) it.next()));
                }
            } else {
                value = entry.getValue();
            }
            arrayList.add(new SmartFormUserFieldInput(entry.getKey(), value));
        }
        return new SmartFormDataInput(String.valueOf(System.currentTimeMillis()), new SmartFormUserInput(arrayList));
    }

    /* renamed from: x3, reason: from getter */
    public final SmartFormSection.SmartFormHeading getSmartFormHeading() {
        return this.smartFormHeading;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<SmartFormLowScrollModuleState> m174124y3() {
        return this.uiStateFlow;
    }

    @NotNull
    /* renamed from: z3 */
    public final Function1<Map<String, ? extends List<String>>, Unit> m174125z3() {
        return this.updateMapOnMultipleValuesChange;
    }
}
