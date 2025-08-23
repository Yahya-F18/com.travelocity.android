package ak1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesNavigateAction;
import ri2.C65483a;
import rz2.C66903q;
import tz2.InterfaceC74571c;

/* compiled from: AffiliatesNavigateAction.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lak1/d;", "Lkc/fj;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak1.b */
/* loaded from: classes18.dex */
public final class C1246b {

    /* compiled from: AffiliatesNavigateAction.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"ak1/b$a", "Lak1/d;", "Lkc/fj;", "affiliatesNavigateAction", "", "b", "(Lkc/fj;)V", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "Ljava/lang/String;", "getBaseUrl", "()Ljava/lang/String;", "baseUrl", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ak1.b$a */
    public static final class a implements InterfaceC1248d<AffiliatesNavigateAction> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata */
        public final String baseUrl;

        public a(InterfaceC3048a interfaceC3048a) {
            this.context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.baseUrl = ((InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I())).getPointOfSaleUrl();
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3800a(AffiliatesNavigateAction affiliatesNavigateAction) {
            if (affiliatesNavigateAction != null) {
                C65483a.m204830c(C65483a.f262433a, this.context, StringsKt.m130358w1(this.baseUrl, '/') + AgentHeaderCreator.AGENT_DIVIDER + StringsKt.m130362y1(affiliatesNavigateAction.getDestination(), '/'), false, false, false, false, false, 124, null);
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesNavigateAction> m3806a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-933512551);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-933512551, i14, -1, "com.eg.shareduicomponents.affiliate.common.actions.affiliateNavigationAction (AffiliatesNavigateAction.kt:9)");
        }
        a aVar = new a(interfaceC3048a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
