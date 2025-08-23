package op1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.common.BreadCrumbLogEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateInitiatedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import com.p063eg.shareduicomponents.checkout.common.NavigateToConfirmationScreenEvent;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jm1.C37206a1;
import jm1.C37214c1;
import jm1.C37232h;
import jm1.C37256n;
import jm1.C37281v0;
import jm1.C37287x0;
import jm1.C37288x1;
import jm1.CardholderNamePrefillPayload;
import jm1.EnumC37215c2;
import jm1.EnumC37258n1;
import jm1.EnumC37291y1;
import jm1.NavigateToConfirmationSignalPayload;
import jm1.UpdateSignalPayload;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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
import p268gk.SmartFormMergeToggle;
import pp1.C60777c;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;

/* compiled from: SmartFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JI\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJM\u0010$\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00142\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010'J7\u0010)\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010*J=\u0010+\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0014H\u0002¢\u0006\u0004\b+\u0010,J/\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140-2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0014H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0000¢\u0006\u0004\b0\u0010\u0003J\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0004H\u0000¢\u0006\u0004\b2\u0010\bJ\u0017\u00103\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0000¢\u0006\u0004\b5\u00106J]\u0010<\u001a\u00020\u000e2\u0006\u00108\u001a\u0002072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\t2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00142\u0006\u0010;\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0004\b<\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010>H\u0000¢\u0006\u0004\b?\u0010@R,\u0010D\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140-0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR/\u0010J\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140-0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR/\u0010P\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0004\u0012\u00020\u000e0K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010W\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\"\u0010_\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010R\u001a\u0004\b]\u0010T\"\u0004\b^\u0010VR\"\u0010c\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010R\u001a\u0004\ba\u0010T\"\u0004\bb\u0010VR0\u0010k\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010>0d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR(\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00040l8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR(\u0010{\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bw\u0010u\u0012\u0004\bz\u0010\u0003\u001a\u0004\bx\u00106\"\u0004\by\u00104R;\u0010\u0080\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140d8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b|\u0010f\u0012\u0004\b\u007f\u0010\u0003\u001a\u0004\b}\u0010h\"\u0004\b~\u0010jR&\u0010\u0084\u0001\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010R\u001a\u0005\b\u0082\u0001\u0010T\"\u0005\b\u0083\u0001\u0010VR;\u0010\u008a\u0001\u001a!\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00140-\u0012\u0004\u0012\u00020\u000e0\u0085\u00018\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R0\u0010\u008e\u0001\u001a\u0016\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008b\u00010\u0014\u0012\u0004\u0012\u00020\u000e0\u0085\u00018\u0006¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u0087\u0001\u001a\u0006\b\u008d\u0001\u0010\u0089\u0001R:\u0010\u0094\u0001\u001a\u001d\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010>\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\u008f\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R'\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0095\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R>\u0010¡\u0001\u001a!\u0012\u0016\u0012\u00140\u0004¢\u0006\u000f\b\u009c\u0001\u0012\n\b\u009d\u0001\u0012\u0005\b\b(\u009e\u0001\u0012\u0004\u0012\u00020\u000e0\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0087\u0001\u001a\u0006\b \u0001\u0010\u0089\u0001¨\u0006¢\u0001"}, m122960d2 = {"Lop1/h;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "inputId", "", "W3", "(Ljava/lang/String;)Z", "Ltz2/u;", "logger", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "L3", "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;)V", "Lmd0/zf3;", "B3", "()Lmd0/zf3;", "", "Luz2/b;", "errors", "", "throwable", "checkoutSessionID", "Lvj0/d;", "signalProvider", "telemetryProvider", "N3", "(Ljava/util/List;Ljava/lang/Throwable;Lmd0/xx1;Ljava/lang/String;Lvj0/d;Ltz2/u;)V", "Lek/a$b;", "result", "Lek/b$d;", "shareableInputIdList", "shouldNavigateToConfirmationScreen", "P3", "(Lek/a$b;Lvj0/d;Ltz2/u;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;Z)V", "J3", "(Lvj0/d;Ltz2/u;Ljava/lang/String;Lmd0/xx1;)V", "orderId", "I3", "(Ltz2/u;Lvj0/d;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;)V", "H3", "(Ltz2/u;Lvj0/d;Ljava/lang/String;Lmd0/xx1;Ljava/util/List;)V", "", "M3", "(Ljava/util/List;)Ljava/util/Map;", "Q3", "bookingIdentifier", "Z3", "v3", "(Ljava/lang/String;)V", "w3", "()Ljava/lang/String;", "Lmd0/u40;", "contextInput", "La03/j;", "viewModel", "sessionToken", "X3", "(Lmd0/u40;Ljava/lang/String;La03/j;Lvj0/d;Lmd0/xx1;Ltz2/u;Ljava/util/List;Ljava/lang/String;Z)V", "Ljm1/b2;", "y3", "()Ljm1/b2;", "Law3/e0;", "d", "Law3/e0;", "_inputValueMapState", "Law3/s0;", "e", "Law3/s0;", "A3", "()Law3/s0;", "inputValueMapState", "Lkotlin/Function2;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "F3", "()Lkotlin/jvm/functions/Function2;", "updateMapOnValueChange", "g", "Z", "K3", "()Z", "T3", "(Z)V", "isFirstInteraction", "", "h", "J", "moduleUpdateStartTime", "i", "isMultiRoomTestEnabled$checkout_productionRelease", "V3", "isMultiRoomTestEnabled", "j", "isDynamicErrorUpdateEnabled$checkout_productionRelease", "S3", "isDynamicErrorUpdateEnabled", "", "k", "Ljava/util/Map;", "getErrorFieldMap$checkout_productionRelease", "()Ljava/util/Map;", "setErrorFieldMap$checkout_productionRelease", "(Ljava/util/Map;)V", "errorFieldMap", "", "l", "Ljava/util/List;", "getFormFieldList$checkout_productionRelease", "()Ljava/util/List;", "setFormFieldList$checkout_productionRelease", "(Ljava/util/List;)V", "formFieldList", "m", "Ljava/lang/String;", "smartFormBookingIdentifierId", "n", "getBookingIdentifierId", "setBookingIdentifierId", "getBookingIdentifierId$annotations", "bookingIdentifierId", "o", "getMultiRoomAutofillMap", "setMultiRoomAutofillMap", "getMultiRoomAutofillMap$annotations", "multiRoomAutofillMap", "p", "isCheckoutPresentedSignalReceived$checkout_productionRelease", "R3", "isCheckoutPresentedSignalReceived", "Lkotlin/Function1;", "q", "Lkotlin/jvm/functions/Function1;", "E3", "()Lkotlin/jvm/functions/Function1;", "updateMapOnMultipleValuesChange", "Lgk/g0$a;", "r", "G3", "updateMultiRoomMappingList", "Lkotlin/Function3;", "s", "Lkotlin/jvm/functions/Function3;", "D3", "()Lkotlin/jvm/functions/Function3;", "updateErrorFieldsState", "Lkotlin/Function0;", "", "t", "Lkotlin/jvm/functions/Function0;", "z3", "()Lkotlin/jvm/functions/Function0;", "getErrorFieldCount", "Lkotlin/ParameterName;", "name", "smartFormField", "u", "C3", "setFormFieldOrder", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: op1.h */
/* loaded from: classes18.dex */
public final class C58180h extends AbstractC4086d1 {

    /* renamed from: v */
    public static final int f231385v = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Map<String, List<String>>> _inputValueMapState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Map<String, List<String>>> inputValueMapState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, List<String>, Unit> updateMapOnValueChange;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isFirstInteraction;

    /* renamed from: h, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isMultiRoomTestEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isDynamicErrorUpdateEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Map<String, ValidationError> errorFieldMap;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<String> formFieldList;

    /* renamed from: m, reason: from kotlin metadata */
    public String smartFormBookingIdentifierId;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String bookingIdentifierId;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public Map<String, List<String>> multiRoomAutofillMap;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isCheckoutPresentedSignalReceived;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Function1<Map<String, ? extends List<String>>, Unit> updateMapOnMultipleValuesChange;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<SmartFormMergeToggle.DataMapping>, Unit> updateMultiRoomMappingList;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, ValidationError, Boolean, Unit> updateErrorFieldsState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> getErrorFieldCount;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> setFormFieldOrder;

    public C58180h() {
        InterfaceC5597e0<Map<String, List<String>>> interfaceC5597e0M25784a = C5629u0.m25784a(C41077t.m123590j());
        this._inputValueMapState = interfaceC5597e0M25784a;
        this.inputValueMapState = C5608k.m25678b(interfaceC5597e0M25784a);
        this.updateMapOnValueChange = new Function2() { // from class: op1.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C58180h.m181966c4(this.f231379d, (String) obj, (List) obj2);
            }
        };
        this.isFirstInteraction = true;
        this.errorFieldMap = new LinkedHashMap();
        this.formFieldList = new ArrayList();
        this.bookingIdentifierId = "Uninitialized";
        this.multiRoomAutofillMap = new LinkedHashMap();
        this.updateMapOnMultipleValuesChange = new Function1() { // from class: op1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58180h.m181965b4(this.f231380d, (Map) obj);
            }
        };
        this.updateMultiRoomMappingList = new Function1() { // from class: op1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58180h.m181967d4(this.f231381d, (List) obj);
            }
        };
        this.updateErrorFieldsState = new Function3() { // from class: op1.e
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C58180h.m181964a4(this.f231382d, (String) obj, (ValidationError) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.getErrorFieldCount = new Function0() { // from class: op1.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C58180h.m181975x3(this.f231383d));
            }
        };
        this.setFormFieldOrder = new Function1() { // from class: op1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58180h.m181962U3(this.f231384d, (String) obj);
            }
        };
    }

    /* renamed from: B3 */
    private final SmartFormDataInput m181957B3() {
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

    /* renamed from: L3 */
    private final void m181958L3(InterfaceC74589u logger, String sessionId, xx1 lineOfBusiness) {
        C37256n.f143137a.m111428d(logger, new ModuleUpdateInitiatedEvent("smartform", null, null, sessionId, lineOfBusiness, null, null, 102, null));
    }

    /* renamed from: M3 */
    private final Map<String, List<String>> m181959M3(List<SmartFormQuery.ShareableInputId> shareableInputIdList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (SmartFormQuery.ShareableInputId shareableInputId : shareableInputIdList) {
            List<String> list = this._inputValueMapState.getValue().get(shareableInputId.getInternalInputId());
            if (list != null) {
                linkedHashMap.put(shareableInputId.getExternalKey(), list);
            }
        }
        return linkedHashMap;
    }

    /* renamed from: N3 */
    private final void m181960N3(List<EGError> errors, Throwable throwable, xx1 lineOfBusiness, String checkoutSessionID, InterfaceC77835d signalProvider, InterfaceC74589u telemetryProvider) {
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
        c37256n.m111427b(telemetryProvider, new ModuleUpdateFailureEvent("smartform", null, null, checkoutSessionID, lineOfBusiness, arrayList, message, null, 134, null), throwable);
        EnumC37258n1 enumC37258n1 = EnumC37258n1.f143139d;
        EGError eGError = (EGError) CollectionsKt.firstOrNull(errors);
        signalProvider.publish(new C37281v0("smartform", new UpdateSignalPayload(null, enumC37258n1, eGError != null ? eGError.getMessage() : null, throwable, null, this.bookingIdentifierId, 17, null)));
    }

    /* renamed from: O3 */
    public static /* synthetic */ void m181961O3(C58180h c58180h, List list, Throwable th4, xx1 xx1Var, String str, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            th4 = null;
        }
        c58180h.m181960N3(list, th4, xx1Var, str, interfaceC77835d, interfaceC74589u);
    }

    /* renamed from: U3 */
    public static final Unit m181962U3(C58180h c58180h, String smartFormField) {
        Intrinsics.checkNotNullParameter(smartFormField, "smartFormField");
        c58180h.formFieldList.add(smartFormField);
        return Unit.f159932a;
    }

    /* renamed from: Y3 */
    public static final Unit m181963Y3(C58180h c58180h, xx1 xx1Var, String str, InterfaceC77835d interfaceC77835d, InterfaceC74589u interfaceC74589u, List list, boolean z14, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) result;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c == null) {
                listM240754c = C41063f.m123527n();
            }
            c58180h.m181960N3(listM240754c, error.getThrowable(), xx1Var, str, interfaceC77835d, interfaceC74589u);
        } else if (result instanceof AbstractC76863d.Success) {
            c58180h.m181986P3((SmartFormMutation.Data) ((AbstractC76863d.Success) result).mo240752a(), interfaceC77835d, interfaceC74589u, str, xx1Var, list, z14);
        } else if (!(result instanceof AbstractC76863d.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.f159932a;
    }

    /* renamed from: a4 */
    public static final Unit m181964a4(C58180h c58180h, String fieldName, ValidationError validationError, boolean z14) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        c58180h.errorFieldMap.put(fieldName, validationError);
        if (z14 && c58180h.isDynamicErrorUpdateEnabled) {
            C33416e.f126056a.m99023f().publish(new C37206a1("smartform", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, c58180h.getErrorFieldCount.invoke(), c58180h.bookingIdentifierId, 1, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: b4 */
    public static final Unit m181965b4(C58180h c58180h, Map updatedValuesMap) {
        Intrinsics.checkNotNullParameter(updatedValuesMap, "updatedValuesMap");
        Map mapM123589B = C41077t.m123589B(c58180h._inputValueMapState.getValue());
        for (Map.Entry entry : updatedValuesMap.entrySet()) {
            mapM123589B.put(entry.getKey(), entry.getValue());
        }
        c58180h._inputValueMapState.mo25601h(mapM123589B);
        if (c58180h.isMultiRoomTestEnabled) {
            Iterator it = updatedValuesMap.entrySet().iterator();
            while (it.hasNext()) {
                c58180h.m181995v3((String) ((Map.Entry) it.next()).getKey());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: c4 */
    public static final Unit m181966c4(C58180h c58180h, String inputId, List values) {
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        Intrinsics.checkNotNullParameter(values, "values");
        Map<String, List<String>> mapM123589B = C41077t.m123589B(c58180h._inputValueMapState.getValue());
        mapM123589B.put(inputId, values);
        c58180h._inputValueMapState.mo25601h(mapM123589B);
        return Unit.f159932a;
    }

    /* renamed from: d4 */
    public static final Unit m181967d4(C58180h c58180h, List dataMapping) {
        Intrinsics.checkNotNullParameter(dataMapping, "dataMapping");
        Iterator it = dataMapping.iterator();
        while (it.hasNext()) {
            SmartFormMergeToggle.DataMapping dataMapping2 = (SmartFormMergeToggle.DataMapping) it.next();
            c58180h.multiRoomAutofillMap.put(dataMapping2.getSourceInputId(), dataMapping2.m90304b());
        }
        return Unit.f159932a;
    }

    /* renamed from: x3 */
    public static final int m181975x3(C58180h c58180h) {
        return CollectionsKt.m123355s0(c58180h.errorFieldMap.values()).size();
    }

    @NotNull
    /* renamed from: A3 */
    public final InterfaceC5625s0<Map<String, List<String>>> m181976A3() {
        return this.inputValueMapState;
    }

    @NotNull
    /* renamed from: C3 */
    public final Function1<String, Unit> m181977C3() {
        return this.setFormFieldOrder;
    }

    @NotNull
    /* renamed from: D3 */
    public final Function3<String, ValidationError, Boolean, Unit> m181978D3() {
        return this.updateErrorFieldsState;
    }

    @NotNull
    /* renamed from: E3 */
    public final Function1<Map<String, ? extends List<String>>, Unit> m181979E3() {
        return this.updateMapOnMultipleValuesChange;
    }

    @NotNull
    /* renamed from: F3 */
    public final Function2<String, List<String>, Unit> m181980F3() {
        return this.updateMapOnValueChange;
    }

    @NotNull
    /* renamed from: G3 */
    public final Function1<List<SmartFormMergeToggle.DataMapping>, Unit> m181981G3() {
        return this.updateMultiRoomMappingList;
    }

    /* renamed from: H3 */
    public final void m181982H3(InterfaceC74589u telemetryProvider, InterfaceC77835d signalProvider, String checkoutSessionID, xx1 lineOfBusiness, List<SmartFormQuery.ShareableInputId> shareableInputIdList) {
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("smartform", null, null, checkoutSessionID, lineOfBusiness, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 70, null));
        signalProvider.publish(new C37287x0("smartform", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, m181959M3(shareableInputIdList), this.bookingIdentifierId, 13, null)));
    }

    /* renamed from: I3 */
    public final void m181983I3(InterfaceC74589u telemetryProvider, InterfaceC77835d signalProvider, String checkoutSessionID, xx1 lineOfBusiness, String orderId) {
        C37256n.f143137a.m111428d(telemetryProvider, new NavigateToConfirmationScreenEvent("smartform", null, null, checkoutSessionID, lineOfBusiness, orderId, 6, null));
        signalProvider.publish(new C37214c1("smartform", new NavigateToConfirmationSignalPayload("smartform", orderId)));
    }

    /* renamed from: J3 */
    public final void m181984J3(InterfaceC77835d signalProvider, InterfaceC74589u telemetryProvider, String checkoutSessionID, xx1 lineOfBusiness) {
        m181961O3(this, C41062e.m123518e(new EGError("Smart form Mutation response is false", C41063f.m123527n(), C41077t.m123590j())), null, lineOfBusiness, checkoutSessionID, signalProvider, telemetryProvider, 2, null);
    }

    /* renamed from: K3, reason: from getter */
    public final boolean getIsFirstInteraction() {
        return this.isFirstInteraction;
    }

    /* renamed from: P3 */
    public final void m181986P3(SmartFormMutation.Data result, InterfaceC77835d signalProvider, InterfaceC74589u telemetryProvider, String checkoutSessionID, xx1 lineOfBusiness, List<SmartFormQuery.ShareableInputId> shareableInputIdList, boolean shouldNavigateToConfirmationScreen) {
        if (result.getSmartForm().getUpdateFormData().getSuccess()) {
            m181982H3(telemetryProvider, signalProvider, checkoutSessionID, lineOfBusiness, shareableInputIdList);
            return;
        }
        String strM189818g = C60777c.m189818g(result, "orderId");
        if (!shouldNavigateToConfirmationScreen || strM189818g == null) {
            m181984J3(signalProvider, telemetryProvider, checkoutSessionID, lineOfBusiness);
        } else {
            m181983I3(telemetryProvider, signalProvider, checkoutSessionID, lineOfBusiness, strM189818g);
        }
    }

    /* renamed from: Q3 */
    public final void m181987Q3() {
        boolean z14;
        Object next;
        Object next2;
        if (this.isCheckoutPresentedSignalReceived) {
            String strM189817f = C60777c.m189817f(this.inputValueMapState.getValue(), "traveler:name:first_name");
            if (strM189817f == null) {
                strM189817f = "";
            }
            String strM189817f2 = C60777c.m189817f(this.inputValueMapState.getValue(), "traveler:name:last_name");
            String str = strM189817f2 != null ? strM189817f2 : "";
            Iterator<T> it = this.errorFieldMap.entrySet().iterator();
            while (true) {
                z14 = false;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (StringsKt.m130301U((CharSequence) ((Map.Entry) next).getKey(), "traveler:name:first_name", false, 2, null)) {
                        break;
                    }
                }
            }
            Map.Entry entry = (Map.Entry) next;
            boolean z15 = (entry != null ? (ValidationError) entry.getValue() : null) == null;
            Iterator<T> it4 = this.errorFieldMap.entrySet().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it4.next();
                    if (StringsKt.m130301U((CharSequence) ((Map.Entry) next2).getKey(), "traveler:name:last_name", false, 2, null)) {
                        break;
                    }
                }
            }
            Map.Entry entry2 = (Map.Entry) next2;
            boolean z16 = (entry2 != null ? (ValidationError) entry2.getValue() : null) == null;
            if (z15 && z16) {
                z14 = true;
            }
            if (strM189817f.length() <= 0 || str.length() <= 0 || !z14) {
                return;
            }
            C33416e.f126056a.m99023f().publish(new C37232h("smartform", new CardholderNamePrefillPayload(strM189817f, str)));
        }
    }

    /* renamed from: R3 */
    public final void m181988R3(boolean z14) {
        this.isCheckoutPresentedSignalReceived = z14;
    }

    /* renamed from: S3 */
    public final void m181989S3(boolean z14) {
        this.isDynamicErrorUpdateEnabled = z14;
    }

    /* renamed from: T3 */
    public final void m181990T3(boolean z14) {
        this.isFirstInteraction = z14;
    }

    /* renamed from: V3 */
    public final void m181991V3(boolean z14) {
        this.isMultiRoomTestEnabled = z14;
    }

    /* renamed from: W3 */
    public final boolean m181992W3(String inputId) {
        if (this.isMultiRoomTestEnabled && this.multiRoomAutofillMap.containsKey(inputId)) {
            return !this.errorFieldMap.containsKey(inputId) || this.errorFieldMap.get(inputId) == null;
        }
        return false;
    }

    /* renamed from: X3 */
    public final void m181993X3(@NotNull ContextInput contextInput, @NotNull final String sessionId, @NotNull C0083j viewModel, @NotNull final InterfaceC77835d signalProvider, @NotNull final xx1 lineOfBusiness, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final List<SmartFormQuery.ShareableInputId> shareableInputIdList, @NotNull String sessionToken, final boolean shouldNavigateToConfirmationScreen) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(shareableInputIdList, "shareableInputIdList");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        if (Intrinsics.m123810e(this.smartFormBookingIdentifierId, this.bookingIdentifierId)) {
            C37256n.m111425c(C37256n.f143137a, telemetryProvider, new BreadCrumbLogEvent("smartform", "multiple_booking_flow_with_same_bookingIdentifier", null, sessionId, lineOfBusiness, C41076s.m123584f(new Pair("submitSmartForm", this.bookingIdentifierId)), 4, null), null, 4, null);
            return;
        }
        this.smartFormBookingIdentifierId = this.bookingIdentifierId;
        this.moduleUpdateStartTime = System.currentTimeMillis();
        m181958L3(telemetryProvider, sessionId, lineOfBusiness);
        C37288x1.m111477a(signalProvider, "smartform", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, null, this.bookingIdentifierId, 29, null));
        String strM189817f = C60777c.m189817f(this.inputValueMapState.getValue(), "contact:phone:country_code");
        if (strM189817f == null || strM189817f.length() == 0) {
            C37256n c37256n = C37256n.f143137a;
            String strM189817f2 = C60777c.m189817f(this.inputValueMapState.getValue(), "contact:phone:country_code");
            if (strM189817f2 == null) {
                strM189817f2 = "";
            }
            c37256n.m111428d(telemetryProvider, new BreadCrumbLogEvent("smartform", "smartform_country_code_empty", null, sessionId, lineOfBusiness, C41076s.m123584f(TuplesKt.m122991a("contact:phone:country_code", strM189817f2)), 4, null));
        }
        C0083j.m233s3(viewModel, new SmartFormMutation(contextInput, sessionId, m181957B3(), AbstractC46506w0.INSTANCE.m146519c(sessionToken)), null, new Function1() { // from class: op1.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C58180h.m181963Y3(this.f231372d, lineOfBusiness, sessionId, signalProvider, telemetryProvider, shareableInputIdList, shouldNavigateToConfirmationScreen, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: Z3 */
    public final boolean m181994Z3(@NotNull String bookingIdentifier) {
        Intrinsics.checkNotNullParameter(bookingIdentifier, "bookingIdentifier");
        if (Intrinsics.m123810e(this.bookingIdentifierId, bookingIdentifier)) {
            return false;
        }
        this.bookingIdentifierId = bookingIdentifier;
        return true;
    }

    /* renamed from: v3 */
    public final void m181995v3(@NotNull String inputId) {
        List<String> list;
        List<String> list2;
        String str;
        Intrinsics.checkNotNullParameter(inputId, "inputId");
        if (!m181992W3(inputId) || (list = this.multiRoomAutofillMap.get(inputId)) == null) {
            return;
        }
        Map<String, List<String>> mapM123589B = C41077t.m123589B(this._inputValueMapState.getValue());
        for (String str2 : list) {
            List<String> list3 = mapM123589B.get(str2);
            if (list3 == null || list3.isEmpty() || ((list2 = mapM123589B.get(str2)) != null && (str = list2.get(0)) != null && StringsKt.m130339n0(str))) {
                List<String> listM123527n = mapM123589B.get(inputId);
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
                mapM123589B.put(str2, listM123527n);
            }
        }
        this._inputValueMapState.mo25601h(mapM123589B);
    }

    @NotNull
    /* renamed from: w3, reason: from getter */
    public final String getBookingIdentifierId() {
        return this.bookingIdentifierId;
    }

    /* renamed from: y3 */
    public final ValidationError m181997y3() {
        Iterator<T> it = this.formFieldList.iterator();
        while (it.hasNext()) {
            ValidationError validationError = this.errorFieldMap.get((String) it.next());
            if (validationError != null) {
                return validationError;
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: z3 */
    public final Function0<Integer> m181998z3() {
        return this.getErrorFieldCount;
    }
}
