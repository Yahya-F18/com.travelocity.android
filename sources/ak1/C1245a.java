package ak1;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk1.C6677a;
import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import ri2.C65483a;
import rz2.C66903q;
import tz2.InterfaceC74571c;

/* compiled from: AffiliatesInternalNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lak1/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lak1/d;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak1.a */
/* loaded from: classes18.dex */
public final class C1245a {

    /* compiled from: AffiliatesInternalNavigation.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"ak1/a$a", "Lak1/d;", "", "deeplink", "", "b", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Lokhttp3/HttpUrl;", "deeplinkUrl", "e", "(Landroid/content/Context;Lokhttp3/HttpUrl;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getBaseUrl", "()Ljava/lang/String;", "baseUrl", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ak1.a$a */
    public static final class a implements InterfaceC1248d<String> {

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
        public void mo3800a(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            String str = StringsKt.m130358w1(this.baseUrl, '/') + AgentHeaderCreator.AGENT_DIVIDER + StringsKt.m130362y1(deeplink, '/');
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(str);
            if (httpUrl != null) {
                String str2 = (String) CollectionsKt.m123365x0(httpUrl.pathSegments(), 0);
                if (Intrinsics.m123810e(str2, "affiliates")) {
                    m3802c(this.context, httpUrl);
                } else if (Intrinsics.m123810e(str2, "shop")) {
                    m3804e(this.context, httpUrl);
                } else {
                    C65483a.m204830c(C65483a.f262433a, this.context, str, false, false, false, false, false, 124, null);
                }
            }
        }

        /* renamed from: c */
        public final void m3802c(Context context, HttpUrl deeplinkUrl) {
            if (Intrinsics.m123810e((String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 1), "tooling")) {
                m3805f(context, deeplinkUrl);
            }
        }

        /* renamed from: d */
        public final void m3803d(Context context, HttpUrl deeplinkUrl) {
            String str = (String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 1);
            String str2 = (String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 2);
            if (!Intrinsics.m123810e((String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 3), TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE)) {
                C6677a.m29004d(context, false, str, str2, 2, null);
                return;
            }
            C65483a c65483a = C65483a.f262433a;
            String string = deeplinkUrl.url().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C65483a.m204830c(c65483a, context, string, false, false, false, false, false, 124, null);
        }

        /* renamed from: e */
        public final void m3804e(Context context, HttpUrl deeplinkUrl) {
            String str = (String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 1);
            String str2 = (String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 2);
            if (Intrinsics.m123810e(str2, TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE)) {
                C65483a c65483a = C65483a.f262433a;
                String string = deeplinkUrl.url().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C65483a.m204830c(c65483a, context, string, false, false, false, false, false, 124, null);
                return;
            }
            if (str2 == null) {
                C6677a.m29004d(context, false, str, null, 10, null);
            } else {
                m3803d(context, deeplinkUrl);
            }
        }

        /* renamed from: f */
        public final void m3805f(Context context, HttpUrl deeplinkUrl) {
            String str = (String) CollectionsKt.m123365x0(deeplinkUrl.pathSegments(), 2);
            if (!Intrinsics.m123810e(str, "collection")) {
                if (Intrinsics.m123810e(str, UIListItemIds.DEALS_COLLECTION_CAROUSEL)) {
                    C6677a.m29002b(context);
                }
            } else {
                String strQueryParameter = deeplinkUrl.queryParameter("collectionId");
                if (strQueryParameter != null) {
                    C6677a.m29001a(context, strQueryParameter);
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC1248d<String> m3799a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1430856);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1430856, i14, -1, "com.eg.shareduicomponents.affiliate.common.actions.affiliateInternalNavigation (AffiliatesInternalNavigation.kt:14)");
        }
        a aVar = new a(interfaceC3048a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
