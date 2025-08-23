package com.experiences.searchentry.containers.searchform.p152ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1514l;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.ComponentActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.experiences.searchentry.containers.searchform.p152ui.SearchFormsActivity;
import kotlin.Function0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nh3.AbstractC55156b;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import ph3.C60082k;
import rh3.C65467a;
import sh3.C68758c;

/* compiled from: SearchFormsActivity.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/experiences/searchentry/containers/searchform/ui/SearchFormsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "renderContent", "Landroid/content/Intent;", CancelUrlParams.intent, "handleDeepLink", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "Lrh3/a;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lrh3/a;", "viewModel", "search-entry_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class SearchFormsActivity extends Hilt_SearchFormsActivity {
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = new C4092f1(Reflection.m123839c(C65467a.class), new C18545c(this), new C18544b(this), new C18546d(null, this));

    /* compiled from: SearchFormsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity$a */
    public static final class C18543a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* compiled from: SearchFormsActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity$a$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SearchFormsActivity f60354d;

            public a(SearchFormsActivity searchFormsActivity) {
                this.f60354d = searchFormsActivity;
            }

            /* renamed from: a */
            public final void m48626a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-163884744, i14, -1, "com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity.renderContent.<anonymous>.<anonymous> (SearchFormsActivity.kt:38)");
                }
                C60082k.m187616b(this.f60354d.getViewModel(), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m48626a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public C18543a() {
        }

        /* renamed from: a */
        public final void m48625a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1484535826, i14, -1, "com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity.renderContent.<anonymous> (SearchFormsActivity.kt:37)");
            }
            Function0.m31516e(C76975c.m241308e(-163884744, true, new a(SearchFormsActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m48625a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity$b */
    public static final class C18544b extends Lambda implements kotlin.jvm.functions.Function0<C4095g1.c> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f60355d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18544b(ComponentActivity componentActivity) {
            super(0);
            this.f60355d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4095g1.c invoke() {
            return this.f60355d.getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity$c */
    public static final class C18545c extends Lambda implements kotlin.jvm.functions.Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f60356d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18545c(ComponentActivity componentActivity) {
            super(0);
            this.f60356d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4098h1 invoke() {
            return this.f60356d.getViewModelStore();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.searchentry.containers.searchform.ui.SearchFormsActivity$d */
    public static final class C18546d extends Lambda implements kotlin.jvm.functions.Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ kotlin.jvm.functions.Function0 f60357d;

        /* renamed from: e */
        public final /* synthetic */ ComponentActivity f60358e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18546d(kotlin.jvm.functions.Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f60357d = function0;
            this.f60358e = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AbstractC78835a invoke() {
            AbstractC78835a abstractC78835a;
            kotlin.jvm.functions.Function0 function0 = this.f60357d;
            return (function0 == null || (abstractC78835a = (AbstractC78835a) function0.invoke()) == null) ? this.f60358e.getDefaultViewModelCreationExtras() : abstractC78835a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C65467a getViewModel() {
        return (C65467a) this.viewModel.getValue();
    }

    private final void handleDeepLink(Intent intent) {
        if (intent == null) {
            return;
        }
        HttpUrl httpUrlM214907a = C68758c.m214907a(intent);
        final boolean zM214908b = C68758c.m214908b(intent);
        getViewModel().m204797r3(httpUrlM214907a, new Function1() { // from class: ph3.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchFormsActivity.handleDeepLink$lambda$0(zM214908b, this, (AbstractC55156b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleDeepLink$lambda$0(boolean z14, SearchFormsActivity searchFormsActivity, AbstractC55156b deepLinkParams) {
        Intrinsics.checkNotNullParameter(deepLinkParams, "deepLinkParams");
        if (z14) {
            searchFormsActivity.getViewModel().m204798s3(searchFormsActivity, deepLinkParams);
        }
        return Unit.f159932a;
    }

    private final void renderContent() {
        C21021e.m61612b(this, null, C76975c.m241306c(1484535826, true, new C18543a()), 1, null);
    }

    @Override // com.experiences.searchentry.containers.searchform.p152ui.Hilt_SearchFormsActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C1514l.m4777b(this, null, null, 3, null);
        if (savedInstanceState == null) {
            handleDeepLink(getIntent());
        }
        renderContent();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleDeepLink(intent);
    }
}
