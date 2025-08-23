package com.expedia.bookings.launch.notificationssoftprompt;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.notificationssoftprompt.PushNotificationsPermissionPromptKt;
import db3.C21575f;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90461h4;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;

/* compiled from: PushNotificationsPermissionPrompt.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a@\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onAccept", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "declined", "onDismiss", "ShowPushNotificationsPermissionPrompt", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "showPushPermissionPrompt", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PushNotificationsPermissionPromptKt {

    /* compiled from: PushNotificationsPermissionPrompt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.notificationssoftprompt.PushNotificationsPermissionPromptKt$ShowPushNotificationsPermissionPrompt$1 */
    public static final class C117791 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onAccept;
        final /* synthetic */ Function1<Boolean, Unit> $onDismiss;

        /* JADX WARN: Multi-variable type inference failed */
        public C117791(Function0<Unit> function0, Function1<? super Boolean, Unit> function1) {
            this.$onAccept = function0;
            this.$onDismiss = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InterfaceC53449i1 invoke$lambda$1$lambda$0() {
            return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$10(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            invoke$lambda$3(interfaceC53449i1, false);
            function1.invoke(Boolean.FALSE);
            return Unit.f159932a;
        }

        private static final boolean invoke$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        private static final void invoke$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            function0.invoke();
            invoke$lambda$3(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            invoke$lambda$3(interfaceC53449i1, false);
            function1.invoke(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            invoke$lambda$3(interfaceC53449i1, false);
            function1.invoke(Boolean.FALSE);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-966854049, i14, -1, "com.expedia.bookings.launch.notificationssoftprompt.ShowPushNotificationsPermissionPrompt.<anonymous> (PushNotificationsPermissionPrompt.kt:16)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-269601515);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.notificationssoftprompt.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PushNotificationsPermissionPromptKt.C117791.invoke$lambda$1$lambda$0();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
            if (invoke$lambda$2(interfaceC53449i1)) {
                interfaceC3048a.mo12271u(-269596988);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAccept) | interfaceC3048a.mo12268t(interfaceC53449i1);
                final Function0<Unit> function0 = this.$onAccept;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.notificationssoftprompt.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PushNotificationsPermissionPromptKt.C117791.invoke$lambda$5$lambda$4(function0, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-269592727);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12268t(this.$onDismiss);
                final Function1<Boolean, Unit> function1 = this.$onDismiss;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.launch.notificationssoftprompt.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PushNotificationsPermissionPromptKt.C117791.invoke$lambda$7$lambda$6(function1, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                Function0 function03 = (Function0) objMo12199O3;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-269588374);
                boolean zMo12268t3 = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12268t(this.$onDismiss);
                final Function1<Boolean, Unit> function12 = this.$onDismiss;
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (zMo12268t3 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.bookings.launch.notificationssoftprompt.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PushNotificationsPermissionPromptKt.C117791.invoke$lambda$9$lambda$8(function12, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                Function0 function04 = (Function0) objMo12199O4;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-269583926);
                boolean zMo12268t4 = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12268t(this.$onDismiss);
                final Function1<Boolean, Unit> function13 = this.$onDismiss;
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (zMo12268t4 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: com.expedia.bookings.launch.notificationssoftprompt.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PushNotificationsPermissionPromptKt.C117791.invoke$lambda$11$lambda$10(function13, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                C90461h4.m263743e(function02, function03, function04, (Function0) objMo12199O5, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ShowPushNotificationsPermissionPrompt(@NotNull final Function0<Unit> onAccept, @NotNull final Function1<? super Boolean, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(423703242);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onAccept) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(423703242, i15, -1, "com.expedia.bookings.launch.notificationssoftprompt.ShowPushNotificationsPermissionPrompt (PushNotificationsPermissionPrompt.kt:14)");
            }
            C21575f.m63402a(0, 0, C76975c.m241308e(-966854049, true, new C117791(onAccept, onDismiss), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.notificationssoftprompt.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PushNotificationsPermissionPromptKt.ShowPushNotificationsPermissionPrompt$lambda$0(onAccept, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowPushNotificationsPermissionPrompt$lambda$0(Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowPushNotificationsPermissionPrompt(function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
