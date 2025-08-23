package jp1;

import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import hp1.EnumC32699d;
import hp1.EnumC32703h;
import hp1.FormAttributes;
import hp1.SmartFormTrackingData;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jm1.ValidationError;
import kotlin.C53498u;
import kotlin.C53513x2;
import kotlin.C75355b;
import kotlin.C75356c;
import kotlin.C77494a;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.jh3;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import p268gk.SmartFormInput;
import p268gk.SmartFormTextInput;
import p662v4.C77246a;
import pp1.C60776b;
import pp1.C60778d;
import sb3.EGDSTextAreaValidation;
import sb3.EnumC68191p;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: SmartFormTextInputField.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001Bë\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\n0\t\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u0013\u0012 \u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e0\u0016\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0018\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0004\u0018\u00010#2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0004H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00104R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00106R\u0014\u0010@\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E²\u0006\u000e\u0010D\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljp1/x;", "Ljp1/e;", "Lgk/m2;", "data", "", "Lgk/b0$c;", "validations", "Lpp1/d;", "smartFormValidationEngine", "Law3/s0;", "", "", "inputValueFlow", "Lkotlin/Function2;", "", "onValueChange", "Lkotlin/Function0;", "publishPrefillSignal", "onUserInteraction", "Lkotlin/Function1;", "Lhp1/g;", "trackFormEvent", "Lkotlin/Function3;", "Ljm1/b2;", "", "updateErrorFieldsState", "setFormFieldEntry", "isPositiveValidationEnabled", "autoFillMultiRoomFields", "<init>", "(Lgk/m2;Ljava/util/List;Lpp1/d;Law3/s0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "M", "(Ljava/util/List;)I", "N", "(Ljava/util/List;)Ljava/lang/Integer;", "result", "P", "(Ljava/util/List;)V", "inputId", "O", "(Ljava/lang/String;)V", "q", "Lgk/m2;", "r", "Lkotlin/jvm/functions/Function0;", "s", "t", "Lkotlin/jvm/functions/Function1;", "u", "Z", Defaults.ABLY_VERSION_PARAM, "Lsb3/p;", "w", "Lsb3/p;", "textInputType", "x", "isTextArea", "y", "I", "maxLength", "z", "Ljava/lang/Integer;", "minLength", "validatedOnFocusChange", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jp1.x */
/* loaded from: classes18.dex */
public final class C37750x extends AbstractC37731e {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final SmartFormTextInput data;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> publishPrefillSignal;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onUserInteraction;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function1<SmartFormTrackingData, Unit> trackFormEvent;

    /* renamed from: u, reason: from kotlin metadata */
    public final boolean isPositiveValidationEnabled;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> autoFillMultiRoomFields;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public EnumC68191p textInputType;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean isTextArea;

    /* renamed from: y, reason: from kotlin metadata */
    public final int maxLength;

    /* renamed from: z, reason: from kotlin metadata */
    public final Integer minLength;

    /* compiled from: SmartFormTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormTextInputField$Content$1$1$1", m123675f = "SmartFormTextInputField.kt", m123676l = {149}, m123677m = "invokeSuspend")
    /* renamed from: jp1.x$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144929d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2306b f144930e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2306b interfaceC2306b, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f144930e = interfaceC2306b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f144930e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f144929d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC2306b interfaceC2306b = this.f144930e;
                this.f144929d = 1;
                if (InterfaceC2306b.m8646b(interfaceC2306b, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C37750x(@NotNull SmartFormTextInput data, List<SmartFormInput.Validation> list, @NotNull C60778d smartFormValidationEngine, @NotNull InterfaceC5625s0<? extends Map<String, ? extends List<String>>> inputValueFlow, @NotNull Function2<? super String, ? super List<String>, Unit> onValueChange, @NotNull Function0<Unit> publishPrefillSignal, @NotNull Function0<Unit> onUserInteraction, @NotNull Function1<? super SmartFormTrackingData, Unit> trackFormEvent, @NotNull Function3<? super String, ? super ValidationError, ? super Boolean, Unit> updateErrorFieldsState, @NotNull Function1<? super String, Unit> setFormFieldEntry, boolean z14, @NotNull Function1<? super String, Unit> autoFillMultiRoomFields) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(smartFormValidationEngine, "smartFormValidationEngine");
        Intrinsics.checkNotNullParameter(inputValueFlow, "inputValueFlow");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(publishPrefillSignal, "publishPrefillSignal");
        Intrinsics.checkNotNullParameter(onUserInteraction, "onUserInteraction");
        Intrinsics.checkNotNullParameter(trackFormEvent, "trackFormEvent");
        Intrinsics.checkNotNullParameter(updateErrorFieldsState, "updateErrorFieldsState");
        Intrinsics.checkNotNullParameter(setFormFieldEntry, "setFormFieldEntry");
        Intrinsics.checkNotNullParameter(autoFillMultiRoomFields, "autoFillMultiRoomFields");
        String inputId = data.getInputId();
        SmartFormTextInput.AnalyticsData analyticsData = data.getAnalyticsData();
        super(inputId, analyticsData != null ? analyticsData.getFieldName() : null, list, inputValueFlow, smartFormValidationEngine, true, onValueChange, trackFormEvent, data.getRequired(), updateErrorFieldsState);
        this.data = data;
        this.publishPrefillSignal = publishPrefillSignal;
        this.onUserInteraction = onUserInteraction;
        this.trackFormEvent = trackFormEvent;
        this.isPositiveValidationEnabled = z14;
        this.autoFillMultiRoomFields = autoFillMultiRoomFields;
        this.maxLength = m112999M(list);
        this.minLength = m113000N(list);
        String value = data.getValue();
        if (value != null && value.length() != 0) {
            onValueChange.invoke(getInputId(), C41062e.m123518e(data.getValue()));
        }
        this.isTextArea = data.getVariant() == jh3.f193674k;
        this.textInputType = C60776b.f241856a.m189811a(data.getVariant().getRawValue());
        setFormFieldEntry.invoke(getInputId());
    }

    /* renamed from: E */
    public static final Unit m112989E(List list, C37750x c37750x, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
        if (str == null || str.length() == 0) {
            Function1<SmartFormTrackingData, Unit> function1 = c37750x.trackFormEvent;
            EnumC32703h enumC32703h = EnumC32703h.f122982m;
            SmartFormTextInput.AnalyticsData analyticsData = c37750x.data.getAnalyticsData();
            function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, new FormAttributes(EnumC32699d.f122953e, null, analyticsData != null ? analyticsData.getFieldName() : null, Boolean.FALSE, null, 18, null), null, null, null, null, null, null, 1014, null));
        }
        if (it.length() <= c37750x.maxLength) {
            c37750x.m112943j().invoke(C41062e.m123518e(it));
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m112990F(C37750x c37750x, List list, InterfaceC3127m interfaceC3127m, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo12973b()) {
            c37750x.onUserInteraction.invoke();
            m112995K(interfaceC53449i1, true);
        } else {
            if (m112994J(interfaceC53449i1)) {
                Function1<List<String>, Unit> function1M112943j = c37750x.m112943j();
                String string = (list == null || (str = (String) CollectionsKt.m123365x0(list, 0)) == null) ? null : StringsKt.m130352t1(str).toString();
                if (string == null) {
                    string = "";
                }
                function1M112943j.invoke(C41062e.m123518e(string));
                c37750x.m113002P(AbstractC37731e.m112935x(c37750x, false, 1, null));
                c37750x.m113001O(c37750x.getInputId());
                c37750x.m112951t(true);
                m112995K(interfaceC53449i1, false);
            }
            c37750x.autoFillMultiRoomFields.invoke(c37750x.getInputId());
        }
        if (c37750x.data.getReadOnly() && it.mo12973b()) {
            interfaceC3127m.mo12894i(C3111e.INSTANCE.m12957a());
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m112991G(List list, C37750x c37750x, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
        if (str == null || str.length() == 0) {
            Function1<SmartFormTrackingData, Unit> function1 = c37750x.trackFormEvent;
            EnumC32703h enumC32703h = EnumC32703h.f122978i;
            SmartFormTextInput.AnalyticsData analyticsData = c37750x.data.getAnalyticsData();
            function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, new FormAttributes(EnumC32699d.f122953e, c37750x.getInputId(), analyticsData != null ? analyticsData.getFieldName() : null, Boolean.valueOf(c37750x.data.getRequired()), null, 16, null), null, null, null, null, null, null, 1014, null));
        }
        c37750x.m112943j().invoke(C41062e.m123518e(it));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m112992H(C37750x c37750x, List list, InterfaceC3127m interfaceC3127m, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo12973b()) {
            c37750x.onUserInteraction.invoke();
            m112995K(interfaceC53449i1, true);
        } else {
            if (m112994J(interfaceC53449i1)) {
                Function1<List<String>, Unit> function1M112943j = c37750x.m112943j();
                String string = (list == null || (str = (String) CollectionsKt.m123365x0(list, 0)) == null) ? null : StringsKt.m130352t1(str).toString();
                if (string == null) {
                    string = "";
                }
                function1M112943j.invoke(C41062e.m123518e(string));
                c37750x.m113002P(AbstractC37731e.m112935x(c37750x, false, 1, null));
                c37750x.m113001O(c37750x.getInputId());
                c37750x.m112951t(true);
                m112995K(interfaceC53449i1, false);
            }
            c37750x.autoFillMultiRoomFields.invoke(c37750x.getInputId());
        }
        if (c37750x.data.getReadOnly() && it.mo12973b()) {
            interfaceC3127m.mo12894i(C3111e.INSTANCE.m12957a());
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m112993I(List list, C37750x c37750x, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
        if (str == null || str.length() == 0) {
            Function1<SmartFormTrackingData, Unit> function1 = c37750x.trackFormEvent;
            EnumC32703h enumC32703h = EnumC32703h.f122978i;
            SmartFormTextInput.AnalyticsData analyticsData = c37750x.data.getAnalyticsData();
            function1.invoke(new SmartFormTrackingData(enumC32703h, null, null, new FormAttributes(EnumC32699d.f122953e, c37750x.getInputId(), analyticsData != null ? analyticsData.getFieldName() : null, Boolean.valueOf(c37750x.data.getRequired()), null, 16, null), null, null, null, null, null, null, 1014, null));
        }
        c37750x.m112943j().invoke(C41062e.m123518e(it));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final boolean m112994J(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: K */
    public static final void m112995K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public static final Unit m112996L(InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b, InterfaceC3114f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.mo12972a()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC2306b, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: M */
    public final int m112999M(List<SmartFormInput.Validation> validations) {
        if (validations == null) {
            return Integer.MAX_VALUE;
        }
        Iterator<T> it = validations.iterator();
        while (it.hasNext()) {
            EgdsMaxLengthInputValidation egdsMaxLengthInputValidation = ((SmartFormInput.Validation) it.next()).getEgdsInputValidation().getEgdsMaxLengthInputValidation();
            if (egdsMaxLengthInputValidation != null) {
                return egdsMaxLengthInputValidation.getMaxLength();
            }
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: N */
    public final Integer m113000N(List<SmartFormInput.Validation> validations) {
        if (validations == null) {
            return null;
        }
        Iterator<T> it = validations.iterator();
        while (it.hasNext()) {
            EgdsMinLengthInputValidation egdsMinLengthInputValidation = ((SmartFormInput.Validation) it.next()).getEgdsInputValidation().getEgdsMinLengthInputValidation();
            if (egdsMinLengthInputValidation != null) {
                return Integer.valueOf(egdsMinLengthInputValidation.getMinLength());
            }
        }
        return null;
    }

    /* renamed from: O */
    public final void m113001O(String inputId) {
        if (StringsKt.m130301U(inputId, "traveler:name:first_name", false, 2, null) || StringsKt.m130301U(inputId, "traveler:name:last_name", false, 2, null)) {
            this.publishPrefillSignal.invoke();
        }
    }

    /* renamed from: P */
    public final void m113002P(List<ValidationError> result) {
        if (result.isEmpty()) {
            mo112931l().invoke(getInputId(), null, Boolean.TRUE);
        } else {
            mo112931l().invoke(getInputId(), new ValidationError(getInputId(), m112944k()), Boolean.TRUE);
        }
    }

    @Override // jp1.AbstractC37731e
    /* renamed from: b */
    public void mo112930b(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        interfaceC3048a.mo12271u(150920324);
        if (C3049b.m12463J()) {
            C3049b.m12472S(150920324, i14, -1, "com.eg.shareduicomponents.checkout.smartform.presentation.ui.common.field.SmartFormTextInputField.Content (SmartFormTextInputField.kt:103)");
        }
        super.mo112930b(modifier, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        final List list = (List) ((Map) C77246a.m242495c(m112942i(), null, null, null, interfaceC3048a, 0, 7).getValue()).get(getInputId());
        interfaceC3048a.mo12271u(-922351153);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-922348878);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C2308d.m8649a();
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O2;
        interfaceC3048a.mo12262r();
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O3 = c53498u;
        }
        final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
        final InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048a.mo12231e(C3448c1.m14927h());
        if (this.isTextArea) {
            interfaceC3048a.mo12271u(1472179583);
            m112951t(true);
            EGDSTextAreaValidation eGDSTextAreaValidation = new EGDSTextAreaValidation(this.minLength, Integer.valueOf(this.maxLength), null, null, null, 28, null);
            String label = this.data.getLabel();
            String strM112938e = m112938e();
            boolean required = this.data.getRequired();
            str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
            str2 = str != null ? str : "";
            String placeholder = this.data.getPlaceholder();
            Modifier modifierM8650b = C2308d.m8650b(C3519q2.m15206a(modifier, "SmartFormTextAreaInputField"), interfaceC2306b);
            interfaceC3048a.mo12271u(-922293790);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12203Q(interfaceC2306b);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: jp1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37750x.m112996L(coroutineScope, interfaceC2306b, (InterfaceC3114f0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12971a = C3113f.m12971a(modifierM8650b, (Function1) objMo12199O4);
            interfaceC3048a.mo12271u(-922327116);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12203Q(this);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: jp1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37750x.m112989E(list, this, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            C75355b.m236223b(label, modifierM12971a, str2, placeholder, strM112938e, eGDSTextAreaValidation, false, false, required, null, 0, null, (Function1) objMo12199O5, interfaceC3048a, EGDSTextAreaValidation.f272800f << 15, 0, 3776);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1474133575);
            if (this.isPositiveValidationEnabled) {
                interfaceC3048a.mo12271u(1474070397);
                String label2 = this.data.getLabel();
                EnumC68191p enumC68191p = this.textInputType;
                String placeholder2 = this.data.getPlaceholder();
                boolean readOnly = this.data.getReadOnly();
                boolean required2 = this.data.getRequired();
                str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
                str2 = str != null ? str : "";
                String instructions = this.data.getInstructions();
                String strM112938e2 = m112938e();
                Modifier modifierM13102a = C3144z.m13102a(C2308d.m8650b(C3519q2.m15206a(modifier, "SmartFormEGDSTeamInputPositiveValidation"), m112937d()), m112939f());
                interfaceC3048a.mo12271u(-922230062);
                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12203Q(interfaceC3127m);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: jp1.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37750x.m112990F(this.f144907d, list, interfaceC3127m, interfaceC53449i1, (InterfaceC3114f0) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12936a = C3107c.m12936a(modifierM13102a, (Function1) objMo12199O6);
                int iM62155d = C21173r.INSTANCE.m62155d();
                interfaceC3048a.mo12271u(-922267069);
                boolean zMo12203Q4 = interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12203Q(this);
                Object objMo12199O7 = interfaceC3048a.mo12199O();
                if (zMo12203Q4 || objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function1() { // from class: jp1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37750x.m112991G(list, this, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O7);
                }
                interfaceC3048a.mo12262r();
                C77494a.m243076c(label2, modifierM12936a, enumC68191p, str2, placeholder2, strM112938e2, instructions, null, null, false, required2, readOnly, iM62155d, null, null, null, null, (Function1) objMo12199O7, interfaceC3048a, 0, 384, 123776);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1477128702);
                String label3 = this.data.getLabel();
                EnumC68191p enumC68191p2 = this.textInputType;
                String placeholder3 = this.data.getPlaceholder();
                boolean readOnly2 = this.data.getReadOnly();
                boolean required3 = this.data.getRequired();
                str = list != null ? (String) CollectionsKt.m123365x0(list, 0) : null;
                str2 = str != null ? str : "";
                String instructions2 = this.data.getInstructions();
                String strM112938e3 = m112938e();
                Modifier modifierM13102a2 = C3144z.m13102a(C2308d.m8650b(C3519q2.m15206a(modifier, "SmartFormTextInputField"), m112937d()), m112939f());
                interfaceC3048a.mo12271u(-922132492);
                boolean zMo12203Q5 = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12203Q(interfaceC3127m);
                Object objMo12199O8 = interfaceC3048a.mo12199O();
                if (zMo12203Q5 || objMo12199O8 == companion.m12453a()) {
                    objMo12199O8 = new Function1() { // from class: jp1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37750x.m112992H(this.f144913d, list, interfaceC3127m, interfaceC53449i1, (InterfaceC3114f0) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O8);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM12936a2 = C3107c.m12936a(modifierM13102a2, (Function1) objMo12199O8);
                int iM62155d2 = C21173r.INSTANCE.m62155d();
                interfaceC3048a.mo12271u(-922169405);
                boolean zMo12203Q6 = interfaceC3048a.mo12203Q(list) | interfaceC3048a.mo12203Q(this);
                Object objMo12199O9 = interfaceC3048a.mo12199O();
                if (zMo12203Q6 || objMo12199O9 == companion.m12453a()) {
                    objMo12199O9 = new Function1() { // from class: jp1.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C37750x.m112993I(list, this, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O9);
                }
                interfaceC3048a.mo12262r();
                C75356c.m236281d(label3, modifierM12936a2, enumC68191p2, str2, placeholder3, strM112938e3, instructions2, null, null, false, required3, readOnly2, iM62155d2, null, null, null, null, (Function1) objMo12199O9, interfaceC3048a, 0, 384, 123776);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
