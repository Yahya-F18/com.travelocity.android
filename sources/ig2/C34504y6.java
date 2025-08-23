package ig2;

import a81.ProductDetailsRoomClosed;
import bb1.RoomsAndRatesRadioButtonSelected;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ew0.CancellationOptionsSelected;
import f21.AdditionalContext;
import f21.ImageGallery;
import f21.ImageGalleryClosed;
import f21.ImageListItem;
import g41.Event;
import g41.Experience;
import g41.MoreDetailsSelected;
import g41.RatePlansItem;
import g41.RoomsItem;
import g61.OptionsButtonSelected;
import h21.ImageGalleryIconSelected;
import h21.ProductListItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l21.ImagePresented;
import m71.PriceDetailSelected;
import n21.ImageScrollSelected;
import n21.UserInterface;
import org.jetbrains.annotations.NotNull;
import pa1.ReserveRoomSelected;
import pa1.SearchRequest;
import q21.ImageSelected;
import qc1.StrikethroughPriceSelected;
import tz2.InterfaceC74590v;

/* compiled from: PropertyUnitCategorizationTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b!\u001aE\u0010\t\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001aa\u0010\u0011\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001ai\u0010\u0015\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aa\u0010\u0017\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aa\u0010\u0019\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001ak\u0010\u001b\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001aE\u0010\u001d\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aW\u0010\u001f\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001f\u0010 \u001aE\u0010!\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\n\u001aE\u0010\"\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\"\u0010\n\u001aE\u0010#\u001a\u00020\b*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b#\u0010$\u001aE\u0010'\u001a\u00020\b*\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b'\u0010$\u001aE\u0010(\u001a\u00020\b*\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b(\u0010$¨\u0006)"}, m122960d2 = {"Ltz2/v;", "", "roomOfferSelectedId", "ratePlanSelectedId", "", "eventName", "eventCategory", "pageName", "", "k", "(Ltz2/v;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "gallerySize", "galleryName", "galleryPosition", "imageId", "productId", "roomPosition", "u", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)V", "galleryMaxPosition", "scrollDirection", "s", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "q", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;)V", "o", "searchId", "w", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;)V", "m", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "y", "(Ltz2/v;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "g", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "roomTypeId", "ratePlanId", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.y6 */
/* loaded from: classes19.dex */
public final class C34504y6 {
    /* renamed from: a */
    public static final void m102759a(@NotNull InterfaceC74590v interfaceC74590v, Integer num, Integer num2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        MoreDetailsSelected.a aVarM85998a = MoreDetailsSelected.INSTANCE.m85998a(new Event(null, eventCategory, eventName, null, null, 25, null), new Experience(pageName));
        aVarM85998a.m85997b(new RoomsItem[]{new RoomsItem(String.valueOf(num), new RatePlansItem[]{new RatePlansItem(String.valueOf(num2))})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM85998a.m85996a(), null, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m102760b(InterfaceC74590v interfaceC74590v, Integer num, Integer num2, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "more_details.selected";
        }
        String str4 = str;
        if ((i14 & 8) != 0) {
            str2 = "rooms_and_rates";
        }
        String str5 = str2;
        if ((i14 & 16) != 0) {
            str3 = "Product Details";
        }
        m102759a(interfaceC74590v, num, num2, str4, str5, str3);
    }

    /* renamed from: c */
    public static final void m102761c(@NotNull InterfaceC74590v interfaceC74590v, String str, String str2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        OptionsButtonSelected.a aVarM86509a = OptionsButtonSelected.INSTANCE.m86509a(new g61.Event(null, eventCategory, eventName, null, null, 25, null), new g61.Experience(pageName));
        aVarM86509a.m86508b(new g61.RoomsItem[]{new g61.RoomsItem(str, new g61.RatePlansItem[]{new g61.RatePlansItem(str2)})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM86509a.m86507a(), null, 2, null);
    }

    /* renamed from: d */
    public static /* synthetic */ void m102762d(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = "options_button.selected";
        }
        String str6 = str3;
        if ((i14 & 8) != 0) {
            str4 = "rooms_and_rates";
        }
        String str7 = str4;
        if ((i14 & 16) != 0) {
            str5 = "Product Details";
        }
        m102761c(interfaceC74590v, str, str2, str6, str7, str5);
    }

    /* renamed from: e */
    public static final void m102763e(@NotNull InterfaceC74590v interfaceC74590v, String str, String str2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        PriceDetailSelected.a aVarM146187a = PriceDetailSelected.INSTANCE.m146187a(new m71.Event(null, eventCategory, eventName, null, null, 25, null), new m71.Experience(pageName));
        aVarM146187a.m146186b(new m71.RoomsItem[]{new m71.RoomsItem(str, new m71.RatePlansItem[]{new m71.RatePlansItem(str2)})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM146187a.m146185a(), null, 2, null);
    }

    /* renamed from: f */
    public static /* synthetic */ void m102764f(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = "price_detail.selected";
        }
        String str6 = str3;
        if ((i14 & 8) != 0) {
            str4 = "rooms_and_rates";
        }
        String str7 = str4;
        if ((i14 & 16) != 0) {
            str5 = "Product Details";
        }
        m102763e(interfaceC74590v, str, str2, str6, str7, str5);
    }

    /* renamed from: g */
    public static final void m102765g(@NotNull InterfaceC74590v interfaceC74590v, String str, String str2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        RoomsAndRatesRadioButtonSelected.a aVarM27613a = RoomsAndRatesRadioButtonSelected.INSTANCE.m27613a(new bb1.Event(null, eventCategory, eventName, null, null, 25, null), new bb1.Experience(pageName));
        aVarM27613a.m27612b(new bb1.RoomsItem[]{new bb1.RoomsItem(str, new bb1.RatePlansItem[]{new bb1.RatePlansItem(str2)})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM27613a.m27611a(), null, 2, null);
    }

    /* renamed from: h */
    public static /* synthetic */ void m102766h(InterfaceC74590v interfaceC74590v, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = "rooms_and_rates_radio_button.selected";
        }
        String str6 = str3;
        if ((i14 & 8) != 0) {
            str4 = "rooms_and_rates";
        }
        String str7 = str4;
        if ((i14 & 16) != 0) {
            str5 = "Product Details";
        }
        m102765g(interfaceC74590v, str, str2, str6, str7, str5);
    }

    /* renamed from: i */
    public static final void m102767i(@NotNull InterfaceC74590v interfaceC74590v, Integer num, Integer num2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        StrikethroughPriceSelected.a aVarM193768a = StrikethroughPriceSelected.INSTANCE.m193768a(new qc1.Event(null, eventCategory, eventName, null, null, 25, null), new qc1.Experience(pageName));
        aVarM193768a.m193767b(new qc1.RoomsItem[]{new qc1.RoomsItem(String.valueOf(num), new qc1.RatePlansItem[]{new qc1.RatePlansItem(String.valueOf(num2))})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM193768a.m193766a(), null, 2, null);
    }

    /* renamed from: j */
    public static /* synthetic */ void m102768j(InterfaceC74590v interfaceC74590v, Integer num, Integer num2, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "more_details.selected";
        }
        String str4 = str;
        if ((i14 & 8) != 0) {
            str2 = "rooms_and_rates";
        }
        String str5 = str2;
        if ((i14 & 16) != 0) {
            str3 = "Product Details";
        }
        m102767i(interfaceC74590v, num, num2, str4, str5, str3);
    }

    /* renamed from: k */
    public static final void m102769k(@NotNull InterfaceC74590v interfaceC74590v, Integer num, Integer num2, @NotNull String eventName, @NotNull String eventCategory, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        CancellationOptionsSelected.a aVarM76620a = CancellationOptionsSelected.INSTANCE.m76620a(new ew0.Event(null, eventCategory, eventName, null, null, 25, null), new ew0.Experience(pageName));
        aVarM76620a.m76619b(new ew0.RoomsItem[]{new ew0.RoomsItem(String.valueOf(num), new ew0.RatePlansItem[]{new ew0.RatePlansItem(String.valueOf(num2))})});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM76620a.m76618a(), null, 2, null);
    }

    /* renamed from: l */
    public static /* synthetic */ void m102770l(InterfaceC74590v interfaceC74590v, Integer num, Integer num2, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str = "cancellation_options.selected";
        }
        String str4 = str;
        if ((i14 & 8) != 0) {
            str2 = "rooms_and_rates";
        }
        String str5 = str2;
        if ((i14 & 16) != 0) {
            str3 = "Product Details";
        }
        m102769k(interfaceC74590v, num, num2, str4, str5, str3);
    }

    /* renamed from: m */
    public static final void m102771m(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String pageName, int i16) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ImageGalleryClosed.a aVarM78034a = ImageGalleryClosed.INSTANCE.m78034a(new f21.Event(null, null, null, null, 15, null), new f21.Experience(pageName), new AdditionalContext(new ImageGallery(galleryName, i14), new ImageListItem[]{new ImageListItem(imageId, i15)}));
        aVarM78034a.m78033b(new f21.RoomsItem[]{new f21.RoomsItem(Integer.valueOf(i16))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM78034a.m78032a(), null, 2, null);
    }

    /* renamed from: n */
    public static /* synthetic */ void m102772n(InterfaceC74590v interfaceC74590v, int i14, String str, int i15, String str2, String str3, int i16, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            str3 = "Product Details";
        }
        m102771m(interfaceC74590v, i14, str, i15, str2, str3, i16);
    }

    /* renamed from: o */
    public static final void m102773o(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String pageName, @NotNull String productId, Integer num, int i16, @NotNull String eventCategory) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        ImageGalleryIconSelected.a aVarM93150a = ImageGalleryIconSelected.INSTANCE.m93150a(new h21.Event(null, eventCategory, null, null, null, 29, null), new h21.Experience(pageName), new h21.AdditionalContext(new h21.ImageGallery(galleryName, i14), new h21.ImageListItem[]{new h21.ImageListItem(i15, imageId)}), new ProductListItem[]{new ProductListItem(productId)});
        aVarM93150a.m93149b(new h21.RoomsItem[]{new h21.RoomsItem(String.valueOf(num), Integer.valueOf(i16))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM93150a.m93148a(), null, 2, null);
    }

    /* renamed from: q */
    public static final void m102775q(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String pageName, @NotNull String productId, Integer num, int i16, @NotNull String eventCategory) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        ImagePresented.a aVarM134972a = ImagePresented.INSTANCE.m134972a(new l21.Event(null, eventCategory, null, null, null, 29, null), new l21.Experience(pageName), new l21.ProductListItem[]{new l21.ProductListItem(productId)}, new l21.AdditionalContext(new l21.ImageGallery(galleryName, i14), new l21.ImageListItem[]{new l21.ImageListItem(imageId, i15)}));
        aVarM134972a.m134971b(new l21.RoomsItem[]{new l21.RoomsItem(String.valueOf(num), Integer.valueOf(i16))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM134972a.m134970a(), null, 2, null);
    }

    /* renamed from: s */
    public static final void m102777s(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, Integer num, int i16, @NotNull String pageName, @NotNull String productId, @NotNull String scrollDirection, @NotNull String eventCategory) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(scrollDirection, "scrollDirection");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        ImageScrollSelected.a aVarM168092a = ImageScrollSelected.INSTANCE.m168092a(new n21.Event(null, eventCategory, null, null, null, 29, null), new n21.Experience(pageName), new n21.AdditionalContext(new n21.ImageListItem[]{new n21.ImageListItem(imageId, Intrinsics.m123810e(scrollDirection, "left") ? i15 + 1 : i15 - 1)}, new n21.ImageGallery(galleryName, i14), new UserInterface(scrollDirection)), new n21.ProductListItem[]{new n21.ProductListItem(productId)});
        aVarM168092a.m168091b(new n21.RoomsItem[]{new n21.RoomsItem(String.valueOf(num), Integer.valueOf(i16))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM168092a.m168090a(), null, 2, null);
    }

    /* renamed from: u */
    public static final void m102779u(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String productId, Integer num, int i16, @NotNull String pageName, @NotNull String eventCategory) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        ImageSelected.a aVarM192997a = ImageSelected.INSTANCE.m192997a(new q21.Event(null, eventCategory, null, null, null, 29, null), new q21.Experience(pageName));
        aVarM192997a.m192995c(new q21.ProductListItem[]{new q21.ProductListItem(productId)});
        aVarM192997a.m192993a(new q21.AdditionalContext(new q21.ImageListItem[]{new q21.ImageListItem(imageId, Integer.valueOf(i15))}, new q21.ImageGallery(galleryName, Integer.valueOf(i14))));
        aVarM192997a.m192996d(new q21.RoomsItem[]{new q21.RoomsItem(String.valueOf(num), Integer.valueOf(i16))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM192997a.m192994b(), null, 2, null);
    }

    /* renamed from: w */
    public static final void m102781w(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String pageName, @NotNull String productId, Integer num, int i16, String str, @NotNull String eventCategory) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        ReserveRoomSelected.a aVarM186935a = ReserveRoomSelected.INSTANCE.m186935a(new pa1.Event(null, eventCategory, null, null, null, 29, null), new pa1.Experience(pageName), new pa1.ProductListItem[]{new pa1.ProductListItem(productId)}, new pa1.AdditionalContext(new pa1.ImageListItem[]{new pa1.ImageListItem(imageId, i15)}, new pa1.ImageGallery(galleryName, i14)), new pa1.RoomsItem[]{new pa1.RoomsItem(String.valueOf(num), i16)});
        if (str != null) {
            aVarM186935a.m186934b(new SearchRequest(str));
        }
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM186935a.m186933a(), null, 2, null);
    }

    /* renamed from: y */
    public static final void m102783y(@NotNull InterfaceC74590v interfaceC74590v, int i14, @NotNull String galleryName, int i15, @NotNull String imageId, @NotNull String pageName, @NotNull String productId, Integer num, int i16) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(galleryName, "galleryName");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        ProductDetailsRoomClosed.a aVarM935a = ProductDetailsRoomClosed.INSTANCE.m935a(new a81.Event(null, null, null, null, null, 31, null), new a81.Experience(pageName));
        aVarM935a.m931a(new a81.AdditionalContext(new a81.ImageGallery(galleryName, Integer.valueOf(i14)), new a81.ImageListItem[]{new a81.ImageListItem(imageId, Integer.valueOf(i15))}));
        aVarM935a.m933c(new a81.ProductListItem[]{new a81.ProductListItem(productId)});
        aVarM935a.m934d(new a81.RoomsItem[]{new a81.RoomsItem(Integer.valueOf(i16), String.valueOf(num))});
        InterfaceC74590v.a.m234668b(interfaceC74590v, aVarM935a.m932b(), null, 2, null);
    }

    /* renamed from: z */
    public static /* synthetic */ void m102784z(InterfaceC74590v interfaceC74590v, int i14, String str, int i15, String str2, String str3, String str4, Integer num, int i16, int i17, Object obj) {
        if ((i17 & 16) != 0) {
            str3 = "Product Details";
        }
        m102783y(interfaceC74590v, i14, str, i15, str2, str3, str4, num, i16);
    }
}
