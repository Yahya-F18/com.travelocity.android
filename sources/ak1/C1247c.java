package ak1;

import android.content.Context;
import android.content.Intent;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p378kc.AffiliatesShareLinkAction;
import p378kc.AffiliatesToast;
import pk1.C60480o0;
import rk1.C65650a;

/* compiled from: AffiliatesShareLinkAction.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "title", "Lak1/d;", "Lkc/mm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;II)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak1.c */
/* loaded from: classes18.dex */
public final class C1247c {

    /* compiled from: AffiliatesShareLinkAction.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"ak1/c$a", "Lak1/d;", "Lkc/mm;", "data", "", "b", "(Lkc/mm;)V", "Landroid/content/Context;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Lrk1/a;", "Lrk1/a;", "getCollectionDetailViewModel", "()Lrk1/a;", "collectionDetailViewModel", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ak1.c$a */
    public static final class a implements InterfaceC1248d<AffiliatesShareLinkAction> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata */
        public final C65650a collectionDetailViewModel;

        /* renamed from: c */
        public final /* synthetic */ String f6373c;

        public a(InterfaceC3048a interfaceC3048a, String str) {
            this.f6373c = str;
            this.context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.collectionDetailViewModel = C60480o0.m188938a(interfaceC3048a, 0);
        }

        @Override // ak1.InterfaceC1248d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3800a(AffiliatesShareLinkAction data) {
            if (data != null) {
                String str = this.f6373c;
                if (data.getUrl().length() == 0) {
                    this.collectionDetailViewModel.m205295V3(new AffiliatesToast(new AffiliatesToast.Toast("AffiliatesToast", data.getToast().getEgdsToast()), null));
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", data.getUrl());
                intent.setType("text/plain");
                if (str != null) {
                    intent.putExtra("android.intent.extra.TITLE", str);
                }
                intent.setFlags(268435456);
                C0149a.startActivity(this.context, Intent.createChooser(intent, null), null);
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<AffiliatesShareLinkAction> m3808a(String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(215748422);
        if ((i15 & 1) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(215748422, i14, -1, "com.eg.shareduicomponents.affiliate.common.actions.affiliatesShareAction (AffiliatesShareLinkAction.kt:12)");
        }
        a aVar = new a(interfaceC3048a, str);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
