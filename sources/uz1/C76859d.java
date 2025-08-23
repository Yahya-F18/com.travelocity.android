package uz1;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bo.DirectFeedbackPageFragment;
import bo.DirectFeedbackPagesFragment;
import bo.DirectFeedbackTextArea;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import ge.EgdsRadioGroup;
import ie.EgdsInputValidation;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import ma.AbstractC46506w0;
import md0.AtoChallengeValidationInput;
import md0.DirectFeedbackValuesInput;
import md0.GraphQLPairInput;
import md0.vg0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p746xn.DirectFeedbackMultiSelectGroup;
import p746xn.DirectFeedbackRadioGroup;
import p816zn.DirectFeedbackInputField;
import rz1.C66880a;
import sz1.InterfaceC71244d;
import tn.DirectFeedbackPromptQuery;
import tn.DirectFeedbackSubmitMutation;
import tz1.AbstractC74568a;
import vn.DFNextPageAction;

/* compiled from: PromptViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 _2\u00020\u0001:\u0001`B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020,2\u0006\u0010!\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106JC\u0010<\u001a\u0002002\f\u00108\u001a\b\u0012\u0004\u0012\u00020 072\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010:\u001a\u0002002\b\u0010;\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u0002000F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010AR \u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010AR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010ER\u0018\u0010S\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020U0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020U0Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]¨\u0006a"}, m122960d2 = {"Luz1/d;", "Landroidx/lifecycle/d1;", "Ltn/a$e;", "data", "", "", "promptContext", "Lkotlin/Function0;", "", "onSubmit", "", "debounceInterval", "<init>", "(Ltn/a$e;Ljava/util/Map;Lkotlin/jvm/functions/Function0;J)V", "refresh", "()V", "v3", "D3", "Lbo/a$a;", "action", "Lsz1/d;", "service", "s3", "(Lbo/a$a;Lsz1/d;)V", "r3", Element.JSON_PROPERTY_KEY, "value", "F3", "(Ljava/lang/String;Ljava/lang/String;)V", "E3", "(Ljava/lang/String;)V", "z3", "Lbo/i$a;", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "x3", "(Lbo/i$a;)V", "G3", "(Lbo/i$a;)Lbo/i$a;", "Lbo/a$d;", ModuleResponse.JSON_PROPERTY_ELEMENT, "I3", "(Lbo/a$d;)Lbo/a$d;", "Lbo/a$b;", "command", "", "isPageValid", "H3", "(Lbo/a$b;Z)Lbo/a$b;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "w3", "(I)V", "Lbo/a;", "y3", "(Lbo/a;)Z", "", "pages", "values", "currentIndex", "destinationId", "t3", "(Ljava/util/List;Ljava/util/Map;ILjava/lang/String;)I", "d", "Ltn/a$e;", "e", "Ljava/util/Map;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "g", "J", "", "h", "Ljava/util/List;", "pageStack", "", "i", "fieldValues", "j", "errorMessages", "k", "lastCommandTimeMs", "l", "Ljava/lang/String;", "arkoseToken", "Law3/e0;", "Ltz1/a;", "m", "Law3/e0;", "_promptState", "Law3/s0;", "n", "Law3/s0;", "u3", "()Law3/s0;", "promptState", "o", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uz1.d */
/* loaded from: classes18.dex */
public final class C76859d extends AbstractC4086d1 {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p */
    public static final int f311874p = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DirectFeedbackPromptQuery.DirectFeedbackPromptById data;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> promptContext;

    /* renamed from: f, reason: from kotlin metadata */
    public Function0<Unit> onSubmit;

    /* renamed from: g, reason: from kotlin metadata */
    public final long debounceInterval;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pageStack;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> fieldValues;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> errorMessages;

    /* renamed from: k, reason: from kotlin metadata */
    public long lastCommandTimeMs;

    /* renamed from: l, reason: from kotlin metadata */
    public String arkoseToken;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC74568a> _promptState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC74568a> promptState;

    /* compiled from: PromptViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Luz1/d$a;", "", "<init>", "()V", "", "value", "", "Lie/g;", "validations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "validation", "b", "(Ljava/lang/String;Lie/g;)Ljava/lang/String;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz1.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m240745a(String value, List<EgdsInputValidation> validations) {
            if (value != null && validations != null) {
                Iterator<T> it = validations.iterator();
                while (it.hasNext()) {
                    String strM240746b = C76859d.INSTANCE.m240746b(value, (EgdsInputValidation) it.next());
                    if (strM240746b != null) {
                        return strM240746b;
                    }
                }
            }
            return null;
        }

        /* renamed from: b */
        public final String m240746b(String value, EgdsInputValidation validation) {
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = validation.getEgdsMaxLengthInputValidation();
            String errorMessage = null;
            if (egdsMaxLengthInputValidation != null && value.length() > egdsMaxLengthInputValidation.getMaxLength()) {
                errorMessage = validation.getErrorMessage();
            }
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = validation.getEgdsMinLengthInputValidation();
            if (egdsMinLengthInputValidation != null && value.length() < egdsMinLengthInputValidation.getMinLength()) {
                errorMessage = validation.getErrorMessage();
            }
            EgdsRegexInputValidationFragment egdsRegexInputValidationFragment = validation.getEgdsRegexInputValidationFragment();
            return (egdsRegexInputValidationFragment == null || new Regex(egdsRegexInputValidationFragment.getPattern()).m130253h(value)) ? errorMessage : validation.getErrorMessage();
        }

        public Companion() {
        }
    }

    /* compiled from: PromptViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz1.d$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f311886a;

        static {
            int[] iArr = new int[vg0.values().length];
            try {
                iArr[vg0.f204732g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vg0.f204734i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vg0.f204735j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[vg0.f204733h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[vg0.f204736k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f311886a = iArr;
        }
    }

    public /* synthetic */ C76859d(DirectFeedbackPromptQuery.DirectFeedbackPromptById directFeedbackPromptById, Map map, Function0 function0, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(directFeedbackPromptById, map, function0, (i14 & 8) != 0 ? 300L : j14);
    }

    /* renamed from: A3 */
    public static final Unit m240724A3(C76859d c76859d, DirectFeedbackSubmitMutation.Data result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getDirectFeedbackSubmit().m232608a().isEmpty() && result.getDirectFeedbackSubmit().getServiceError() == null) {
            c76859d.m240741w3(c76859d.m240739t3(c76859d.data.getDirectFeedbackPagesFragment().m29229a(), c76859d.fieldValues, ((Number) CollectionsKt.m123304G0(c76859d.pageStack)).intValue(), null));
            Function0<Unit> function0 = c76859d.onSubmit;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            c76859d.errorMessages.clear();
            c76859d._promptState.setValue(new AbstractC74568a.Error(c76859d._promptState.getValue().getPage()));
        }
        return Unit.f159932a;
    }

    /* renamed from: B3 */
    public static final Unit m240725B3(C76859d c76859d, List list) {
        c76859d._promptState.setValue(new AbstractC74568a.Error(c76859d._promptState.getValue().getPage()));
        return Unit.f159932a;
    }

    /* renamed from: C3 */
    public static final Unit m240726C3(C76859d c76859d) {
        c76859d._promptState.setValue(new AbstractC74568a.Loading(c76859d._promptState.getValue().getPage()));
        return Unit.f159932a;
    }

    private final void refresh() {
        m240741w3(((Number) CollectionsKt.m123304G0(this.pageStack)).intValue());
    }

    /* renamed from: v3 */
    private final void m240730v3() {
        if (this.pageStack.size() > 1) {
            C41068k.m123554O(this.pageStack);
        }
        m240741w3(((Number) CollectionsKt.m123304G0(this.pageStack)).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00be  */
    /* renamed from: D3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m240731D3() {
        /*
            r7 = this;
            aw3.s0<tz1.a> r0 = r7.promptState
            java.lang.Object r0 = r0.getValue()
            tz1.a r0 = (tz1.AbstractC74568a) r0
            bo.i$a r0 = r0.getPage()
            if (r0 == 0) goto Lc7
            tn.a$e r1 = r7.data
            bo.i r1 = r1.getDirectFeedbackPagesFragment()
            java.util.List r1 = r1.m29229a()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L47
            java.lang.Object r2 = r1.next()
            r4 = r2
            bo.i$a r4 = (bo.DirectFeedbackPagesFragment.Page) r4
            bo.a r4 = r4.getDirectFeedbackPageFragment()
            java.lang.String r4 = r4.getId()
            if (r4 == 0) goto L43
            bo.a r5 = r0.getDirectFeedbackPageFragment()
            java.lang.String r5 = r5.getId()
            boolean r4 = r4.equals(r5)
            goto L44
        L43:
            r4 = 0
        L44:
            if (r4 == 0) goto L1e
            goto L48
        L47:
            r2 = r3
        L48:
            bo.i$a r2 = (bo.DirectFeedbackPagesFragment.Page) r2
            bo.a r0 = r0.getDirectFeedbackPageFragment()
            java.util.List r0 = r0.m29181f()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L5d:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L74
            java.lang.Object r4 = r0.next()
            r5 = r4
            bo.a$d r5 = (bo.DirectFeedbackPageFragment.Element) r5
            boolean r5 = rz1.C66880a.m209665e(r5)
            if (r5 == 0) goto L5d
            r1.add(r4)
            goto L5d
        L74:
            java.util.Iterator r0 = r1.iterator()
        L78:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc7
            java.lang.Object r1 = r0.next()
            bo.a$d r1 = (bo.DirectFeedbackPageFragment.Element) r1
            java.lang.String r1 = rz1.C66880a.m209663c(r1)
            if (r2 == 0) goto Lbe
            bo.a r4 = r2.getDirectFeedbackPageFragment()
            if (r4 == 0) goto Lbe
            java.util.List r4 = r4.m29181f()
            if (r4 == 0) goto Lbe
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L9c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Lb4
            java.lang.Object r5 = r4.next()
            r6 = r5
            bo.a$d r6 = (bo.DirectFeedbackPageFragment.Element) r6
            java.lang.String r6 = rz1.C66880a.m209663c(r6)
            boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r6, r1)
            if (r6 == 0) goto L9c
            goto Lb5
        Lb4:
            r5 = r3
        Lb5:
            bo.a$d r5 = (bo.DirectFeedbackPageFragment.Element) r5
            if (r5 == 0) goto Lbe
            java.lang.String r4 = rz1.C66880a.m209662b(r5)
            goto Lbf
        Lbe:
            r4 = r3
        Lbf:
            if (r4 != 0) goto Lc3
            java.lang.String r4 = ""
        Lc3:
            r7.m240733F3(r1, r4)
            goto L78
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uz1.C76859d.m240731D3():void");
    }

    /* renamed from: E3 */
    public final void m240732E3(String value) {
        this.arkoseToken = value;
    }

    /* renamed from: F3 */
    public final void m240733F3(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.fieldValues.put(key, value);
        refresh();
    }

    /* renamed from: G3 */
    public final DirectFeedbackPagesFragment.Page m240734G3(DirectFeedbackPagesFragment.Page page) {
        List listQ1;
        if (page == null) {
            return null;
        }
        boolean zM240743y3 = m240743y3(page.getDirectFeedbackPageFragment());
        DirectFeedbackPageFragment directFeedbackPageFragment = page.getDirectFeedbackPageFragment();
        List<DirectFeedbackPageFragment.Element> listM29181f = page.getDirectFeedbackPageFragment().m29181f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM29181f, 10));
        Iterator<T> it = listM29181f.iterator();
        while (it.hasNext()) {
            arrayList.add(m240736I3((DirectFeedbackPageFragment.Element) it.next()));
        }
        List listQ12 = CollectionsKt.m123352q1(arrayList);
        List<DirectFeedbackPageFragment.Command> listM29179d = page.getDirectFeedbackPageFragment().m29179d();
        if (listM29179d != null) {
            List<DirectFeedbackPageFragment.Command> list = listM29179d;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it4 = list.iterator();
            while (it4.hasNext()) {
                arrayList2.add(m240735H3((DirectFeedbackPageFragment.Command) it4.next(), zM240743y3));
            }
            listQ1 = CollectionsKt.m123352q1(arrayList2);
        } else {
            listQ1 = null;
        }
        return DirectFeedbackPagesFragment.Page.m29230b(page, null, DirectFeedbackPageFragment.m29176b(directFeedbackPageFragment, null, null, null, listQ12, null, listQ1, null, null, 215, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    /* renamed from: H3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bo.DirectFeedbackPageFragment.Command m240735H3(bo.DirectFeedbackPageFragment.Command r10, boolean r11) {
        /*
            r9 = this;
            r9 = 0
            if (r11 != 0) goto L22
            bo.a$a r11 = r10.getAction()
            if (r11 == 0) goto Le
            vn.a r11 = r11.getDFNextPageAction()
            goto Lf
        Le:
            r11 = r9
        Lf:
            if (r11 != 0) goto L1f
            bo.a$a r11 = r10.getAction()
            if (r11 == 0) goto L1c
            vn.g r11 = r11.getDFSubmitAction()
            goto L1d
        L1c:
            r11 = r9
        L1d:
            if (r11 == 0) goto L22
        L1f:
            r11 = 1
        L20:
            r6 = r11
            goto L24
        L22:
            r11 = 0
            goto L20
        L24:
            ke.w3 r0 = r10.getUiPrimaryButton()
            if (r0 == 0) goto L36
            r7 = 31
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            ke.w3 r9 = ke.UiPrimaryButton.m120950b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L36:
            r3 = r9
            r5 = 11
            r6 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            r0 = r10
            bo.a$b r9 = bo.DirectFeedbackPageFragment.Command.m29190b(r0, r1, r2, r3, r4, r5, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: uz1.C76859d.m240735H3(bo.a$b, boolean):bo.a$b");
    }

    /* renamed from: I3 */
    public final DirectFeedbackPageFragment.Element m240736I3(DirectFeedbackPageFragment.Element element) {
        DirectFeedbackRadioGroup directFeedbackRadioGroupM262999b;
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroupM262981b;
        DirectFeedbackInputField directFeedbackInputFieldM277110b;
        DirectFeedbackRadioGroup directFeedbackRadioGroup = element.getDirectFeedbackRadioGroup();
        DirectFeedbackTextArea directFeedbackTextAreaM29239a = null;
        if (directFeedbackRadioGroup != null) {
            directFeedbackRadioGroupM262999b = DirectFeedbackRadioGroup.m262999b(directFeedbackRadioGroup, null, null, EgdsRadioGroup.m88365b(directFeedbackRadioGroup.getEgdsRadioGroup(), this.errorMessages.containsKey(C66880a.m209663c(element)) ? this.errorMessages.get(C66880a.m209663c(element)) : directFeedbackRadioGroup.getEgdsRadioGroup().getErrorMessage(), null, null, this.fieldValues.containsKey(C66880a.m209663c(element)) ? this.fieldValues.get(C66880a.m209663c(element)) : directFeedbackRadioGroup.getEgdsRadioGroup().getSelected(), 6, null), 3, null);
        } else {
            directFeedbackRadioGroupM262999b = null;
        }
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = element.getDirectFeedbackMultiSelectGroup();
        if (directFeedbackMultiSelectGroup != null) {
            directFeedbackMultiSelectGroupM262981b = DirectFeedbackMultiSelectGroup.m262981b(directFeedbackMultiSelectGroup, null, null, null, null, null, this.fieldValues.containsKey(C66880a.m209663c(element)) ? this.fieldValues.get(C66880a.m209663c(element)) : directFeedbackMultiSelectGroup.getSelected(), 31, null);
        } else {
            directFeedbackMultiSelectGroupM262981b = null;
        }
        DirectFeedbackInputField directFeedbackInputField = element.getDirectFeedbackInputField();
        if (directFeedbackInputField != null) {
            directFeedbackInputFieldM277110b = DirectFeedbackInputField.m277110b(directFeedbackInputField, null, this.fieldValues.containsKey(C66880a.m209663c(element)) ? this.fieldValues.get(C66880a.m209663c(element)) : directFeedbackInputField.getValue(), null, this.errorMessages.containsKey(C66880a.m209663c(element)) ? this.errorMessages.get(C66880a.m209663c(element)) : directFeedbackInputField.getErrorMessage(), null, false, null, null, null, null, null, 2037, null);
        } else {
            directFeedbackInputFieldM277110b = null;
        }
        DirectFeedbackTextArea directFeedbackTextArea = element.getDirectFeedbackTextArea();
        if (directFeedbackTextArea != null) {
            directFeedbackTextAreaM29239a = directFeedbackTextArea.m29239a((8190 & 1) != 0 ? directFeedbackTextArea.errorMessage : this.errorMessages.containsKey(C66880a.m209663c(element)) ? this.errorMessages.get(C66880a.m209663c(element)) : directFeedbackTextArea.getErrorMessage(), (8190 & 2) != 0 ? directFeedbackTextArea.instructions : null, (8190 & 4) != 0 ? directFeedbackTextArea.isEditable : false, (8190 & 8) != 0 ? directFeedbackTextArea.label : null, (8190 & 16) != 0 ? directFeedbackTextArea.leftIcon : null, (8190 & 32) != 0 ? directFeedbackTextArea.maxRows : null, (8190 & 64) != 0 ? directFeedbackTextArea.minRows : null, (8190 & 128) != 0 ? directFeedbackTextArea.name : null, (8190 & 256) != 0 ? directFeedbackTextArea.placeholder : null, (8190 & 512) != 0 ? directFeedbackTextArea.readOnly : false, (8190 & 1024) != 0 ? directFeedbackTextArea.required : null, (8190 & 2048) != 0 ? directFeedbackTextArea.rightIcon : null, (8190 & 4096) != 0 ? directFeedbackTextArea.validations : null, (8190 & Segment.SIZE) != 0 ? directFeedbackTextArea.value : this.fieldValues.containsKey(C66880a.m209663c(element)) ? this.fieldValues.get(C66880a.m209663c(element)) : directFeedbackTextArea.getValue());
        }
        return DirectFeedbackPageFragment.Element.m29199b(element, null, null, null, null, directFeedbackRadioGroupM262999b, directFeedbackTextAreaM29239a, directFeedbackMultiSelectGroupM262981b, directFeedbackInputFieldM277110b, 15, null);
    }

    /* renamed from: r3 */
    public final void m240737r3() {
        this._promptState.setValue(new AbstractC74568a.Ready(this._promptState.getValue().getPage()));
    }

    /* renamed from: s3 */
    public final void m240738s3(@NotNull DirectFeedbackPageFragment.Action action, @NotNull InterfaceC71244d service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastCommandTimeMs >= this.debounceInterval) {
            m240744z3(action, service);
        }
        this.lastCommandTimeMs = jCurrentTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0 A[EDGE_INSN: B:55:0x00f0->B:50:0x00f0 BREAK  A[LOOP:1: B:15:0x004b->B:58:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec A[EDGE_INSN: B:57:0x00ec->B:47:0x00ec BREAK  A[LOOP:2: B:23:0x0076->B:64:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[LOOP:1: B:15:0x004b->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:2: B:23:0x0076->B:64:?, LOOP_END, SYNTHETIC] */
    /* renamed from: t3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m240739t3(java.util.List<bo.DirectFeedbackPagesFragment.Page> r7, java.util.Map<java.lang.String, java.lang.String> r8, int r9, java.lang.String r10) {
        /*
            r6 = this;
            java.lang.String r6 = ""
            if (r10 != 0) goto L6
            r0 = r6
            goto L7
        L6:
            r0 = r10
        L7:
            int r0 = r0.length()
            if (r0 <= 0) goto L3b
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r8 = 10
            int r8 = kotlin.collections.C41064g.m123540y(r7, r8)
            r6.<init>(r8)
            java.util.Iterator r7 = r7.iterator()
        L1e:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L36
            java.lang.Object r8 = r7.next()
            bo.i$a r8 = (bo.DirectFeedbackPagesFragment.Page) r8
            bo.a r8 = r8.getDirectFeedbackPageFragment()
            java.lang.String r8 = r8.getId()
            r6.add(r8)
            goto L1e
        L36:
            int r6 = r6.indexOf(r10)
            return r6
        L3b:
            r10 = 1
            int r9 = r9 + r10
            int r0 = r7.size()
            java.util.List r9 = r7.subList(r9, r0)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L4b:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r0 = r9.next()
            r1 = r0
            bo.i$a r1 = (bo.DirectFeedbackPagesFragment.Page) r1
            bo.a r1 = r1.getDirectFeedbackPageFragment()
            java.util.List r1 = r1.m29180e()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L72
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L72
        L6f:
            r4 = r10
            goto Lec
        L72:
            java.util.Iterator r1 = r1.iterator()
        L76:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r1.next()
            bo.a$c r2 = (bo.DirectFeedbackPageFragment.DisplayCondition) r2
            md0.vg0 r3 = r2.getConditionType()
            int[] r4 = uz1.C76859d.b.f311886a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            r4 = 0
            if (r3 == r10) goto Ld1
            r5 = 2
            if (r3 == r5) goto Lb6
            r5 = 3
            if (r3 == r5) goto La5
            r2 = 4
            if (r3 == r2) goto L9d
            r2 = 5
            if (r3 != r2) goto L9f
        L9d:
            r2 = r4
            goto Lea
        L9f:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        La5:
            java.lang.String r3 = r2.getFieldId()
            java.lang.Object r3 = r8.get(r3)
            java.lang.String r2 = r2.getExpectedValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r2)
            goto Lea
        Lb6:
            kotlin.text.Regex r3 = new kotlin.text.Regex
            java.lang.String r5 = r2.getExpectedValue()
            r3.<init>(r5)
            java.lang.String r2 = r2.getFieldId()
            java.lang.Object r2 = r8.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto Lcc
            r2 = r6
        Lcc:
            boolean r2 = r3.m130249b(r2)
            goto Lea
        Ld1:
            java.lang.String r3 = r2.getExpectedValue()
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            java.lang.String r2 = r2.getFieldId()
            java.lang.Object r2 = r8.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = java.lang.Boolean.parseBoolean(r2)
            if (r3 != r2) goto L9d
            r2 = r10
        Lea:
            if (r2 != 0) goto L76
        Lec:
            if (r4 == 0) goto L4b
            goto Lf0
        Lef:
            r0 = 0
        Lf0:
            bo.i$a r0 = (bo.DirectFeedbackPagesFragment.Page) r0
            int r6 = kotlin.collections.CollectionsKt.m123369z0(r7, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: uz1.C76859d.m240739t3(java.util.List, java.util.Map, int, java.lang.String):int");
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC5625s0<AbstractC74568a> m240740u3() {
        return this.promptState;
    }

    /* renamed from: w3 */
    public final void m240741w3(int index) {
        if (((Number) CollectionsKt.m123304G0(this.pageStack)).intValue() != index) {
            this.pageStack.add(Integer.valueOf(index));
        }
        m240742x3((DirectFeedbackPagesFragment.Page) CollectionsKt.m123365x0(this.data.getDirectFeedbackPagesFragment().m29229a(), index));
    }

    /* renamed from: x3 */
    public final void m240742x3(DirectFeedbackPagesFragment.Page page) {
        this._promptState.setValue(new AbstractC74568a.Ready(m240734G3(page)));
    }

    /* renamed from: y3 */
    public final boolean m240743y3(DirectFeedbackPageFragment page) {
        boolean z14;
        boolean z15;
        List<DirectFeedbackPageFragment.Element> listM29181f = page.m29181f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM29181f) {
            if (C66880a.m209668h((DirectFeedbackPageFragment.Element) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C66880a.m209663c((DirectFeedbackPageFragment.Element) it.next()));
        }
        ArrayList<String> arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(this.fieldValues.get((String) it4.next()));
        }
        if (arrayList3.isEmpty()) {
            z14 = true;
        } else {
            for (String str : arrayList3) {
                if (str == null) {
                    str = "";
                }
                if (str.length() <= 0) {
                    z14 = false;
                    break;
                }
            }
            z14 = true;
        }
        List<DirectFeedbackPageFragment.Element> listM29181f2 = page.m29181f();
        ArrayList<DirectFeedbackPageFragment.Element> arrayList4 = new ArrayList();
        for (Object obj2 : listM29181f2) {
            if (C66880a.m209664d((DirectFeedbackPageFragment.Element) obj2) != null) {
                arrayList4.add(obj2);
            }
        }
        if (arrayList4.isEmpty()) {
            z15 = true;
        } else {
            for (DirectFeedbackPageFragment.Element element : arrayList4) {
                Companion companion = INSTANCE;
                String str2 = this.fieldValues.get(C66880a.m209663c(element));
                List<EgdsInputValidation> listM209664d = C66880a.m209664d(element);
                Intrinsics.m123812g(listM209664d);
                if (companion.m240745a(str2, listM209664d) != null) {
                    z15 = false;
                    break;
                }
            }
            z15 = true;
        }
        return z14 && z15;
    }

    /* renamed from: z3 */
    public final void m240744z3(DirectFeedbackPageFragment.Action action, InterfaceC71244d service) {
        DFNextPageAction dFNextPageAction = action.getDFNextPageAction();
        if (dFNextPageAction != null) {
            m240741w3(m240739t3(this.data.getDirectFeedbackPagesFragment().m29229a(), this.fieldValues, ((Number) CollectionsKt.m123304G0(this.pageStack)).intValue(), dFNextPageAction.getDestinationId()));
        }
        if (action.getDFPreviousPageAction() != null) {
            m240731D3();
            m240730v3();
        }
        if (action.getDFSubmitAction() != null) {
            DirectFeedbackPromptQuery.OnArkoseChallenge onArkoseChallengeM209661a = C66880a.m209661a(this.data);
            if (onArkoseChallengeM209661a != null && this.arkoseToken == null) {
                this._promptState.setValue(new AbstractC74568a.ArkoseProtect(this._promptState.getValue().getPage(), onArkoseChallengeM209661a.getApiKey(), action));
                return;
            }
            String id4 = this.data.getId();
            Map<String, String> map = this.fieldValues;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new GraphQLPairInput(entry.getKey(), entry.getValue()));
            }
            Map<String, String> map2 = this.promptContext;
            ArrayList arrayList2 = new ArrayList(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                arrayList2.add(new GraphQLPairInput(entry2.getKey(), entry2.getValue()));
            }
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            service.mo222891a(id4, new DirectFeedbackValuesInput(companion.m146518b(new AtoChallengeValidationInput(companion.m146518b(this.arkoseToken))), arrayList2, arrayList), new Function1() { // from class: uz1.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C76859d.m240724A3(this.f311870d, (DirectFeedbackSubmitMutation.Data) obj);
                }
            }, new Function1() { // from class: uz1.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C76859d.m240725B3(this.f311871d, (List) obj);
                }
            }, new Function0() { // from class: uz1.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76859d.m240726C3(this.f311872d);
                }
            });
        }
    }

    public C76859d(@NotNull DirectFeedbackPromptQuery.DirectFeedbackPromptById data, @NotNull Map<String, String> promptContext, Function0<Unit> function0, long j14) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(promptContext, "promptContext");
        this.data = data;
        this.promptContext = promptContext;
        this.onSubmit = function0;
        this.debounceInterval = j14;
        List<Integer> listM123533t = C41063f.m123533t(-1, 0);
        this.pageStack = listM123533t;
        this.fieldValues = new LinkedHashMap();
        this.errorMessages = new LinkedHashMap();
        InterfaceC5597e0<AbstractC74568a> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC74568a.Ready(m240734G3((DirectFeedbackPagesFragment.Page) CollectionsKt.m123365x0(data.getDirectFeedbackPagesFragment().m29229a(), ((Number) CollectionsKt.m123304G0(listM123533t)).intValue()))));
        this._promptState = interfaceC5597e0M25784a;
        this.promptState = C5608k.m25678b(interfaceC5597e0M25784a);
    }
}
