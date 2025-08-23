package com.expedia.hotels.infosite.details.fullScreenGallery;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4098h1;
import androidx.view.ComponentActivity;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity;
import com.expedia.hotels.infosite.details.fullScreenGallery.model.SelectedItemImageData;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryViewModelFactory;
import com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModel;
import com.expedia.hotels.infosite.details.fullScreenGallery.viewModel.FullScreenGalleryViewModelImpl;
import java.util.List;
import kotlin.C53493s2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EnumC54975x;
import nq1.ImageCarouselData;
import of2.AbstractC57466a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import sc2.C68226j0;

/* compiled from: FullScreenGalleryActivity.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/fullScreenGallery/FullScreenGalleryActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "factory", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryViewModelFactory;", "getFactory", "()Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryViewModelFactory;", "setFactory", "(Lcom/expedia/hotels/infosite/details/fullScreenGallery/repository/FullScreenGalleryViewModelFactory;)V", "viewModel", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/viewModel/FullScreenGalleryViewModel;", "getViewModel", "()Lcom/expedia/hotels/infosite/details/fullScreenGallery/viewModel/FullScreenGalleryViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onToolbarBackAction", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FullScreenGalleryActivity extends ComponentActivity {
    public static final int $stable = 8;
    public FullScreenGalleryViewModelFactory factory;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public FullScreenGalleryActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(FullScreenGalleryViewModelImpl.class), new Function0<C4098h1>() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f52596d.getFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity$special$$inlined$viewModels$default$3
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void onToolbarBackAction() {
        getOnBackPressedDispatcher().m4808l();
    }

    @NotNull
    public final FullScreenGalleryViewModelFactory getFactory() {
        FullScreenGalleryViewModelFactory fullScreenGalleryViewModelFactory = this.factory;
        if (fullScreenGalleryViewModelFactory != null) {
            return fullScreenGalleryViewModelFactory;
        }
        Intrinsics.m123828w("factory");
        return null;
    }

    @NotNull
    public final FullScreenGalleryViewModel getViewModel() {
        return (FullScreenGalleryViewModel) this.viewModel.getValue();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        getViewModel().onOrientationChanged(newConfig.orientation);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().onOrientationChanged(getResources().getConfiguration().orientation);
        AppThemeKt.setAppContent$default(this, null, C76975c.m241306c(1402172925, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity.onCreate.1

            /* compiled from: FullScreenGalleryActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity$onCreate$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ FullScreenGalleryActivity this$0;

                public AnonymousClass1(FullScreenGalleryActivity fullScreenGalleryActivity) {
                    this.this$0 = fullScreenGalleryActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(FullScreenGalleryActivity fullScreenGalleryActivity, int i14) {
                    fullScreenGalleryActivity.onToolbarBackAction();
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(FullScreenGalleryActivity fullScreenGalleryActivity, AbstractC57466a it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it instanceof AbstractC57466a.a) {
                        fullScreenGalleryActivity.getViewModel().onImageChanged(((AbstractC57466a.a) it).getIndex());
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(2020674967, i14, -1, "com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity.onCreate.<anonymous>.<anonymous> (FullScreenGalleryActivity.kt:26)");
                    }
                    SelectedItemImageData selectedItemImageData = (SelectedItemImageData) C53493s2.m167615b(this.this$0.getViewModel().getSelectedData(), null, interfaceC3048a, 0, 1).getValue();
                    List<ImageCarouselData> data = selectedItemImageData.getData();
                    int selectedIndex = selectedItemImageData.getSelectedIndex();
                    EnumC54975x enumC54975x = (EnumC54975x) C53493s2.m167615b(this.this$0.getViewModel().getToolbarType(), null, interfaceC3048a, 0, 1).getValue();
                    boolean zIsPinchToZoomEnabled = this.this$0.getViewModel().isPinchToZoomEnabled();
                    interfaceC3048a.mo12271u(-78772658);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                    final FullScreenGalleryActivity fullScreenGalleryActivity = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FullScreenGalleryActivity.C153841.AnonymousClass1.invoke$lambda$1$lambda$0(fullScreenGalleryActivity, ((Integer) obj).intValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-78770530);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                    final FullScreenGalleryActivity fullScreenGalleryActivity2 = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.hotels.infosite.details.fullScreenGallery.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FullScreenGalleryActivity.C153841.AnonymousClass1.invoke$lambda$3$lambda$2(fullScreenGalleryActivity2, (AbstractC57466a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C68226j0.m214068z(null, null, null, data, selectedIndex, zIsPinchToZoomEnabled, false, null, null, function1, enumC54975x, null, (Function1) objMo12199O2, interfaceC3048a, 0, 0, 2503);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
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
                    C3049b.m12472S(1402172925, i14, -1, "com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity.onCreate.<anonymous> (FullScreenGalleryActivity.kt:25)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(2020674967, true, new AnonymousClass1(FullScreenGalleryActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setFactory(@NotNull FullScreenGalleryViewModelFactory fullScreenGalleryViewModelFactory) {
        Intrinsics.checkNotNullParameter(fullScreenGalleryViewModelFactory, "<set-?>");
        this.factory = fullScreenGalleryViewModelFactory;
    }
}
