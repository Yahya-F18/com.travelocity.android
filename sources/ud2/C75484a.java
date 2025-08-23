package ud2;

import cd2.AbstractC7918j1;
import cd2.CardLinkData;
import cd2.LodgingCardData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19427e;
import com.google.gson.C19435m;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import qr2.AbstractC62980f;
import qr2.EnumC62975a;
import tz2.InterfaceC74590v;

/* compiled from: LodgingListingCardClickedAnalytics.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0019*\u00020\u000bH\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u0004\u0018\u00010\u0019*\u00020\u000b2\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lud2/a;", "", "<init>", "()V", "Ltz2/v;", "tracking", "Lcd2/j1$e;", "propertyListInteraction", "", "e", "(Ltz2/v;Lcd2/j1$e;)V", "Lcd2/k;", "lodgingCardData", "", "cardIndex", "Lud2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcd2/k;I)Lud2/i;", "", "jsonString", "dataObject", "Lcom/google/gson/e;", "gson", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;Lcom/google/gson/e;)Ljava/lang/String;", "Lke/m4$a;", "g", "(Lcd2/k;)Lke/m4$a;", PhoneLaunchActivity.TAG, "Lud2/f;", "b", "()Lud2/f;", UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "h", "(Lcd2/k;Ljava/lang/String;)Lke/m4$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ud2.a */
/* loaded from: classes19.dex */
public final class C75484a {

    /* renamed from: a */
    @NotNull
    public static final C75484a f305671a = new C75484a();

    /* renamed from: d */
    public static /* synthetic */ String m236659d(C75484a c75484a, String str, Object obj, C19427e c19427e, int i14, Object obj2) {
        if ((i14 & 4) != 0) {
            c19427e = new C19427e();
        }
        return c75484a.m236662c(str, obj, c19427e);
    }

    @NotNull
    /* renamed from: a */
    public final UisAllHotelProducts m236660a(@NotNull LodgingCardData lodgingCardData, int cardIndex) {
        Intrinsics.checkNotNullParameter(lodgingCardData, "lodgingCardData");
        Integer intOrNull = StringsKt.toIntOrNull(lodgingCardData.getId());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
        String header = lodgingCardData.getHeader();
        return new UisAllHotelProducts(1, C41062e.m123518e(new UisAllHotelProduct(iIntValue, "HOTELS", false, new PinnedResultData(!(header == null || header.length() == 0)), false, cardIndex + 1)));
    }

    @NotNull
    /* renamed from: b */
    public final PageIdentity m236661b() {
        return new PageIdentity(20, "H", "page.Hotel-Search");
    }

    @NotNull
    /* renamed from: c */
    public final String m236662c(@NotNull String jsonString, @NotNull Object dataObject, @NotNull C19427e gson) throws JsonIOException {
        C19435m c19435m;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(dataObject, "dataObject");
        Intrinsics.checkNotNullParameter(gson, "gson");
        try {
            c19435m = (C19435m) gson.m53906l(jsonString, C19435m.class);
        } catch (JsonSyntaxException unused) {
            c19435m = new C19435m();
        }
        for (Map.Entry<String, AbstractC19433k> entry : gson.m53897D(dataObject).m53956k().m53964C()) {
            Intrinsics.m123812g(entry);
            c19435m.m53972u(entry.getKey(), entry.getValue());
        }
        String strM53916w = gson.m53916w(c19435m);
        Intrinsics.checkNotNullExpressionValue(strM53916w, "toJson(...)");
        return strM53916w;
    }

    /* renamed from: e */
    public final void m236663e(@NotNull InterfaceC74590v tracking, @NotNull AbstractC7918j1.e propertyListInteraction) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(propertyListInteraction, "propertyListInteraction");
        if (propertyListInteraction.getAnalyticsData() == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UisAllHotelProducts uisAllHotelProductsM236660a = m236660a(propertyListInteraction.getData(), propertyListInteraction.getCardIndex());
        UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessageM236664f = m236664f(propertyListInteraction.getData());
        String messageContent = uisPrimeMessageM236664f != null ? uisPrimeMessageM236664f.getMessageContent() : null;
        UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessageM236665g = m236665g(propertyListInteraction.getData());
        String messageContent2 = uisPrimeMessageM236665g != null ? uisPrimeMessageM236665g.getMessageContent() : null;
        if (messageContent == null) {
            messageContent = "{}";
        }
        linkedHashMap.put("allHotelProducts", m236659d(this, messageContent, uisAllHotelProductsM236660a, null, 4, null));
        linkedHashMap.put(CarConstants.KEY_PAGE_IDENTITY, new C19427e().m53917x(m236661b()));
        if (messageContent2 != null) {
            linkedHashMap.put("searchMetaGlobal", messageContent2);
        }
        linkedHashMap.put(RewardsTrackingProviderFactoryKt.EVENTS, "analytics.login_banner_tracking");
        if (propertyListInteraction.getData().getMediaSection().getTravelAdsVideoContainer() != null) {
            AbstractC62980f.Video video = new AbstractC62980f.Video(null, EnumC62975a.f251219d, 1, null);
            linkedHashMap.put(video.m196016a(), new C19427e().m53917x(video));
        }
        tracking.trackEvent(propertyListInteraction.getAnalyticsData().getEventName(), propertyListInteraction.getAnalyticsData().getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String(), vr0.f205000g.getRawValue(), linkedHashMap);
    }

    /* renamed from: f */
    public final UisPrimeClientSideAnalytics.UisPrimeMessage m236664f(@NotNull LodgingCardData lodgingCardData) {
        Intrinsics.checkNotNullParameter(lodgingCardData, "<this>");
        return m236666h(lodgingCardData, "allHotelProducts");
    }

    /* renamed from: g */
    public final UisPrimeClientSideAnalytics.UisPrimeMessage m236665g(@NotNull LodgingCardData lodgingCardData) {
        Intrinsics.checkNotNullParameter(lodgingCardData, "<this>");
        return m236666h(lodgingCardData, "searchMetaGlobal");
    }

    /* renamed from: h */
    public final UisPrimeClientSideAnalytics.UisPrimeMessage m236666h(LodgingCardData lodgingCardData, String str) {
        UisPrimeClientSideAnalytics intersectionAnalytics;
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        CardLinkData cardLink = lodgingCardData.getCardLink();
        Object obj = null;
        if (cardLink == null || (intersectionAnalytics = cardLink.getIntersectionAnalytics()) == null || (listM120756c = intersectionAnalytics.m120756c()) == null) {
            return null;
        }
        Iterator<T> it = listM120756c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((UisPrimeClientSideAnalytics.UisPrimeMessage) next).getSchemaName(), str)) {
                obj = next;
                break;
            }
        }
        return (UisPrimeClientSideAnalytics.UisPrimeMessage) obj;
    }
}
