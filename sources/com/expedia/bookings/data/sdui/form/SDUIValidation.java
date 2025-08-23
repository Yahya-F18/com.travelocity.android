package com.expedia.bookings.data.sdui.form;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import nw3.C56352m;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66281s2;

/* compiled from: SDUIValidation.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0007\u0016\u0017\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "", "<init>", "()V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/expedia/bookings/data/sdui/form/SDUIValidation;Lqw3/d;Lpw3/f;)V", "", "getErrorMessage", "()Ljava/lang/String;", "errorMessage", "Companion", "Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIMinLengthInputValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIMultiEmailValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIRegexInputValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIRequiredInputValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUISingleEmailValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIUnknownInputValidation;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public abstract class SDUIValidation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: com.expedia.bookings.data.sdui.form.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDUIValidation._init_$_anonymous_();
        }
    });

    /* compiled from: SDUIValidation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/SDUIValidation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) SDUIValidation.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<SDUIValidation> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIValidation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return new C56352m("com.expedia.bookings.data.sdui.form.SDUIValidation", Reflection.m123839c(SDUIValidation.class), new KClass[]{Reflection.m123839c(SDUIMaxLengthInputValidation.class), Reflection.m123839c(SDUIMinLengthInputValidation.class), Reflection.m123839c(SDUIMultiEmailValidation.class), Reflection.m123839c(SDUIRegexInputValidation.class), Reflection.m123839c(SDUIRequiredInputValidation.class), Reflection.m123839c(SDUISingleEmailValidation.class), Reflection.m123839c(SDUIUnknownInputValidation.class)}, new InterfaceC56343d[]{SDUIMaxLengthInputValidation$$serializer.INSTANCE, SDUIMinLengthInputValidation$$serializer.INSTANCE, SDUIMultiEmailValidation$$serializer.INSTANCE, SDUIRegexInputValidation$$serializer.INSTANCE, SDUIRequiredInputValidation$$serializer.INSTANCE, SDUISingleEmailValidation$$serializer.INSTANCE, SDUIUnknownInputValidation$$serializer.INSTANCE}, new Annotation[0]);
    }

    @NotNull
    public abstract String getErrorMessage();

    private SDUIValidation() {
    }

    public /* synthetic */ SDUIValidation(int i14, C66281s2 c66281s2) {
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(SDUIValidation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
    }
}
