package com.expedia.bookings.nextclick;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1514l;
import androidx.view.C1529x;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import db3.C21575f;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.q33;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import w62.C78934v;
import w62.NextClickExpConfiguration;

/* compiled from: NextClickExperienceActivity.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0015R!\u0010\u0004\u001a\u00020\u00058FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/nextclick/NextClickExperienceActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/nextclick/NextClickExperienceViewModel;", "getViewModel$annotations", "getViewModel", "()Lcom/expedia/bookings/nextclick/NextClickExperienceViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NextClickExperienceActivity extends Hilt_NextClickExperienceActivity {

    @NotNull
    public static final String EXPERIENCE_VIEW = "experience_view";

    @NotNull
    public static final String PROPERTY_TYPE_ID = "property_type_id";

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public static final int $stable = 8;

    public NextClickExperienceActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(NextClickExperienceViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity$special$$inlined$viewModels$default$3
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
    public final NextClickExperienceViewModel getViewModel() {
        return (NextClickExperienceViewModel) this.viewModel.getValue();
    }

    @Override // com.expedia.bookings.nextclick.Hilt_NextClickExperienceActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C1514l.m4777b(this, null, C1529x.INSTANCE.m4829c(0, 0), 1, null);
        C21021e.m61612b(this, null, C76975c.m241306c(1554400018, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.1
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
                    C3049b.m12472S(1554400018, i14, -1, "com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.<anonymous> (NextClickExperienceActivity.kt:46)");
                }
                Bundle extras = NextClickExperienceActivity.this.getIntent().getExtras();
                final String string = null;
                String string2 = extras != null ? extras.getString(NextClickExperienceActivity.EXPERIENCE_VIEW) : null;
                if (string2 == null) {
                    string2 = "";
                }
                final q33 propertyTypesOffersView = NextClickUtilsKt.parsePropertyTypesOffersView(string2);
                Bundle bundle = savedInstanceState;
                if (bundle == null || !bundle.containsKey(NextClickExperienceActivity.PROPERTY_TYPE_ID)) {
                    Bundle extras2 = NextClickExperienceActivity.this.getIntent().getExtras();
                    if (extras2 != null) {
                        string = extras2.getString(NextClickExperienceActivity.PROPERTY_TYPE_ID);
                    }
                } else {
                    string = savedInstanceState.getString(NextClickExperienceActivity.PROPERTY_TYPE_ID);
                }
                if (string == null || StringsKt.m130339n0(string) || propertyTypesOffersView == q33.f198153i) {
                    NextClickExperienceActivity.this.finish();
                } else {
                    NextClickExperienceActivity.this.getViewModel().requestPropertyTypesOffers(string);
                    final NextClickExperienceActivity nextClickExperienceActivity = NextClickExperienceActivity.this;
                    C21575f.m63402a(0, 0, C76975c.m241308e(-814041928, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.1.1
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
                                C3049b.m12472S(-814041928, i15, -1, "com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.<anonymous>.<anonymous> (NextClickExperienceActivity.kt:55)");
                            }
                            final NextClickExperienceActivity nextClickExperienceActivity2 = nextClickExperienceActivity;
                            final q33 q33Var = propertyTypesOffersView;
                            final String str = string;
                            kotlin.Function0.m31516e(C76975c.m241308e(-1313822242, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-1313822242, i16, -1, "com.expedia.bookings.nextclick.NextClickExperienceActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (NextClickExperienceActivity.kt:56)");
                                    }
                                    NextClickExperienceActivityKt.PropertyTypesOffersQueryDataResponseHandler(nextClickExperienceActivity2.getViewModel(), C78934v.m247808y(q33Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, 0.0f, 0L, interfaceC3048a3, 0, 0, 16382), str, interfaceC3048a3, NextClickExpConfiguration.f323871j << 3);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, 384, 3);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @NoTestCoverageGenerated
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString(PROPERTY_TYPE_ID, getViewModel().getTypeContext());
        super.onSaveInstanceState(outState);
    }

    @NoTestCoverageGenerated
    public static /* synthetic */ void getViewModel$annotations() {
    }
}
