package com.expedia.bookings.affiliate.managecollection;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import kotlin.AffiliatesClientContextInputConfig;
import kotlin.C36771f4;
import kotlin.C36823j8;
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
import pk1.C60466h0;
import rz2.C66892f0;

/* compiled from: CollectionDetailActivity.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/managecollection/CollectionDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CollectionDetailActivity extends Hilt_CollectionDetailActivity {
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

    @Override // com.expedia.bookings.affiliate.managecollection.Hilt_CollectionDetailActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(173351579, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity.onCreate.1

            /* compiled from: CollectionDetailActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity$onCreate$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ CollectionDetailActivity this$0;

                public AnonymousClass1(CollectionDetailActivity collectionDetailActivity) {
                    this.this$0 = collectionDetailActivity;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1$lambda$0(CollectionDetailActivity collectionDetailActivity) {
                    collectionDetailActivity.finish();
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
                        C3049b.m12472S(1925859137, i14, -1, "com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity.onCreate.<anonymous>.<anonymous> (CollectionDetailActivity.kt:30)");
                    }
                    C36771f4 c36771f4 = C36771f4.f141304a;
                    c36771f4.m110182m(C66892f0.m209675E(interfaceC3048a, 0));
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    c36771f4.m110180k(new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, companion.m146518b(new AffiliatesPartnerContextInput(companion.m146518b(this.this$0.getAffiliateTokenSource().getToken()))), 15, null)).m110312a());
                    Bundle extras = this.this$0.getIntent().getExtras();
                    String string = extras != null ? extras.getString(CollectionDetailActivityKt.COLLECTION_ID) : null;
                    if (string != null) {
                        final CollectionDetailActivity collectionDetailActivity = this.this$0;
                        interfaceC3048a.mo12271u(-770188265);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(collectionDetailActivity);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: com.expedia.bookings.affiliate.managecollection.a
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CollectionDetailActivity.C99891.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(collectionDetailActivity);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        interfaceC3048a.mo12262r();
                        C60466h0.m188891j(string, (Function0) objMo12199O, null, interfaceC3048a, 0, 4);
                    }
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
                    C3049b.m12472S(173351579, i14, -1, "com.expedia.bookings.affiliate.managecollection.CollectionDetailActivity.onCreate.<anonymous> (CollectionDetailActivity.kt:29)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(1925859137, true, new AnonymousClass1(CollectionDetailActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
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
