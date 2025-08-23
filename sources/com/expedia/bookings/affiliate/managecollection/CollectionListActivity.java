package com.expedia.bookings.affiliate.managecollection;

import android.os.Bundle;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.affiliate.managecollection.CollectionListActivity;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.AffiliatesClientContextInputConfig;
import kotlin.C36771f4;
import kotlin.C36823j8;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C90456d;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.AffiliatesPartnerContextInput;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;

/* compiled from: CollectionListActivity.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/managecollection/CollectionListActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CollectionListActivity extends Hilt_CollectionListActivity {
    public static final int $stable = 8;
    public AffiliateTokenSource affiliateTokenSource;

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        AffiliateTokenSource affiliateTokenSource = this.affiliateTokenSource;
        if (affiliateTokenSource != null) {
            return affiliateTokenSource;
        }
        Intrinsics.m123828w("affiliateTokenSource");
        return null;
    }

    @Override // com.expedia.bookings.affiliate.managecollection.Hilt_CollectionListActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C36771f4 c36771f4 = C36771f4.f141304a;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        c36771f4.m110180k(new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, companion.m146518b(new AffiliatesPartnerContextInput(companion.m146518b(getAffiliateTokenSource().getToken()))), 15, null)).m110312a());
        C21021e.m61612b(this, null, C76975c.m241306c(1666563585, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.managecollection.CollectionListActivity.onCreate.1

            /* compiled from: CollectionListActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.affiliate.managecollection.CollectionListActivity$onCreate$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ CollectionListActivity this$0;

                public AnonymousClass1(CollectionListActivity collectionListActivity) {
                    this.this$0 = collectionListActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$4$lambda$1$lambda$0(CollectionListActivity collectionListActivity) {
                    collectionListActivity.finish();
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
                        C3049b.m12472S(-1917639257, i14, -1, "com.expedia.bookings.affiliate.managecollection.CollectionListActivity.onCreate.<anonymous>.<anonymous> (CollectionListActivity.kt:41)");
                    }
                    Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47206S3(interfaceC3048a, C18516a.f60311b), null, 2, null);
                    final CollectionListActivity collectionListActivity = this.this$0;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.mo12169B()) {
                        interfaceC3048a.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    interfaceC3048a.mo12271u(-1422201622);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(collectionListActivity);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: com.expedia.bookings.affiliate.managecollection.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CollectionListActivity.C99901.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(collectionListActivity);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function0 function0 = (Function0) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1422200459);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: com.expedia.bookings.affiliate.managecollection.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.f159932a;
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C90456d.m237467d(function0, null, (Function0) objMo12199O2, interfaceC3048a, 384, 2);
                    interfaceC3048a.mo12244l();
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
                    C3049b.m12472S(1666563585, i14, -1, "com.expedia.bookings.affiliate.managecollection.CollectionListActivity.onCreate.<anonymous> (CollectionListActivity.kt:40)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(-1917639257, true, new AnonymousClass1(CollectionListActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }
}
