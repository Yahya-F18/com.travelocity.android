package com.expedia.profile.avatar;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.profile.avatar.AvatarActivity;
import hz2.C33416e;
import kotlin.C61262k;
import kotlin.C61322w;
import kotlin.ImageConfiguration;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: AvatarActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/profile/avatar/AvatarActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/profile/avatar/UploadProfileViewModel;", "uploadProfileViewModel$delegate", "Lkotlin/Lazy;", "getUploadProfileViewModel", "()Lcom/expedia/profile/avatar/UploadProfileViewModel;", "uploadProfileViewModel", "Lpw1/k;", "addOrChangeProfilePicViewModel$delegate", "getAddOrChangeProfilePicViewModel", "()Lpw1/k;", "addOrChangeProfilePicViewModel", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class AvatarActivity extends Hilt_AvatarActivity {
    public static final int $stable = 8;

    /* renamed from: addOrChangeProfilePicViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy addOrChangeProfilePicViewModel;

    /* renamed from: uploadProfileViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy uploadProfileViewModel;

    public AvatarActivity() {
        final Function0 function0 = null;
        this.uploadProfileViewModel = new C4092f1(Reflection.m123839c(UploadProfileViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
        this.addOrChangeProfilePicViewModel = new C4092f1(Reflection.m123839c(C61262k.class), new Function0<C4098h1>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.profile.avatar.AvatarActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    @NotNull
    public final C61262k getAddOrChangeProfilePicViewModel() {
        return (C61262k) this.addOrChangeProfilePicViewModel.getValue();
    }

    @NotNull
    public final UploadProfileViewModel getUploadProfileViewModel() {
        return (UploadProfileViewModel) this.uploadProfileViewModel.getValue();
    }

    @Override // com.expedia.profile.avatar.Hilt_AvatarActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(-1206939875, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.avatar.AvatarActivity.onCreate.1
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
                    C3049b.m12472S(-1206939875, i14, -1, "com.expedia.profile.avatar.AvatarActivity.onCreate.<anonymous> (AvatarActivity.kt:19)");
                }
                C33416e c33416e = C33416e.f126056a;
                final AvatarActivity avatarActivity = AvatarActivity.this;
                c33416e.m99020b(C76975c.m241308e(-343500171, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.avatar.AvatarActivity.onCreate.1.1

                    /* compiled from: AvatarActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.profile.avatar.AvatarActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895471 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ AvatarActivity this$0;

                        public C895471(AvatarActivity avatarActivity) {
                            this.this$0 = avatarActivity;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(AvatarActivity avatarActivity, ImageConfiguration imageConfig) {
                            Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
                            if (imageConfig.getMd5Hash() == null) {
                                avatarActivity.getUploadProfileViewModel().updateBaseUrl(imageConfig.getUploadUrl());
                            }
                            avatarActivity.getUploadProfileViewModel().saveAvatar(imageConfig.getCategory(), String.valueOf(imageConfig.getUri().getPath()), imageConfig.getMd5Hash(), avatarActivity.getAddOrChangeProfilePicViewModel(), imageConfig.getUploadUrl());
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(AvatarActivity avatarActivity) {
                            avatarActivity.finish();
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(AvatarActivity avatarActivity) {
                            avatarActivity.finish();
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
                                C3049b.m12472S(3781354, i14, -1, "com.expedia.profile.avatar.AvatarActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AvatarActivity.kt:21)");
                            }
                            if (this.this$0.getUploadProfileViewModel().getContext() != null) {
                                ContextInput context = this.this$0.getUploadProfileViewModel().getContext();
                                Intrinsics.m123812g(context);
                                UniversalProfileContextInput universalProfileContext = this.this$0.getUploadProfileViewModel().getUniversalProfileContext();
                                C61262k addOrChangeProfilePicViewModel = this.this$0.getAddOrChangeProfilePicViewModel();
                                interfaceC3048a.mo12271u(-135715795);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final AvatarActivity avatarActivity = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.profile.avatar.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return AvatarActivity.C175341.AnonymousClass1.C895471.invoke$lambda$1$lambda$0(avatarActivity, (ImageConfiguration) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                Function1 function1 = (Function1) objMo12199O;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-135684319);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                final AvatarActivity avatarActivity2 = this.this$0;
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function0() { // from class: com.expedia.profile.avatar.b
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AvatarActivity.C175341.AnonymousClass1.C895471.invoke$lambda$3$lambda$2(avatarActivity2);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                Function0 function0 = (Function0) objMo12199O2;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-135686015);
                                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                                final AvatarActivity avatarActivity3 = this.this$0;
                                Object objMo12199O3 = interfaceC3048a.mo12199O();
                                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O3 = new Function0() { // from class: com.expedia.profile.avatar.c
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AvatarActivity.C175341.AnonymousClass1.C895471.invoke$lambda$5$lambda$4(avatarActivity3);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O3);
                                }
                                interfaceC3048a.mo12262r();
                                C61322w.m191493l(context, universalProfileContext, addOrChangeProfilePicViewModel, function1, function0, (Function0) objMo12199O3, interfaceC3048a, C61262k.f243598A << 6, 0);
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-343500171, i15, -1, "com.expedia.profile.avatar.AvatarActivity.onCreate.<anonymous>.<anonymous> (AvatarActivity.kt:20)");
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(3781354, true, new C895471(avatarActivity), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }
}
