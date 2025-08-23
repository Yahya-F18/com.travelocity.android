package com.expedia.bookings.sdui.factory;

import com.expedia.android.design.C9671R;
import com.expedia.bookings.AccessibilityExtensionsKt;
import com.expedia.bookings.androidcommon.utils.ResourceFinder;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIllustration;
import com.expedia.bookings.data.sdui.SDUIMark;
import com.expedia.bookings.data.sdui.SDUISpotlight;
import com.expedia.bookings.data.sdui.SDUIUri;
import com.expedia.bookings.data.sdui.trips.SDUISlimCard;
import com.expedia.bookings.data.sdui.trips.SDUISlimCardSubText;
import com.expedia.bookings.sdui.TripsSlimCardViewModel;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import gd3.EGDSIconSpotlightAttributes;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59868b;

/* compiled from: TripsSlimCardFactory.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsSlimCardFactory;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "clickListenerFactory", "Lcom/expedia/bookings/sdui/factory/GraphicDrawableResIdHolderFactory;", "graphicFactory", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "resourceFinder", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;Lcom/expedia/bookings/sdui/factory/GraphicDrawableResIdHolderFactory;Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lcom/expedia/bookings/data/sdui/SDUISpotlight;", "Lpc3/b;", "toEGDSSpotlightTheme", "(Lcom/expedia/bookings/data/sdui/SDUISpotlight;)Lpc3/b;", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;", "card", "", "isClickable", "", "getContentDescription", "(Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;Z)Ljava/lang/String;", "slimCard", "Lj23/d$z0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUISlimCard;)Lj23/d$z0;", "Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "Lcom/expedia/bookings/sdui/factory/GraphicDrawableResIdHolderFactory;", "Lcom/expedia/bookings/androidcommon/utils/ResourceFinder;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsSlimCardFactoryImpl implements TripsSlimCardFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGClickListenerFactory clickListenerFactory;

    @NotNull
    private final GraphicDrawableResIdHolderFactory graphicFactory;

    @NotNull
    private final ResourceFinder resourceFinder;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: TripsSlimCardFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SDUISpotlight.values().length];
            try {
                iArr[SDUISpotlight.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SDUISpotlight.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SDUISpotlight.STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SDUISpotlight.POSITIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TripsSlimCardFactoryImpl(@NotNull EGClickListenerFactory clickListenerFactory, @NotNull GraphicDrawableResIdHolderFactory graphicFactory, @NotNull ResourceFinder resourceFinder, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(clickListenerFactory, "clickListenerFactory");
        Intrinsics.checkNotNullParameter(graphicFactory, "graphicFactory");
        Intrinsics.checkNotNullParameter(resourceFinder, "resourceFinder");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.clickListenerFactory = clickListenerFactory;
        this.graphicFactory = graphicFactory;
        this.resourceFinder = resourceFinder;
        this.stringSource = stringSource;
    }

    private final String getContentDescription(SDUISlimCard card, boolean isClickable) {
        SDUIIcon icon;
        String string;
        SDUIMark mark;
        String contentDescription = card.getContentDescription();
        if (contentDescription == null || contentDescription.length() == 0) {
            StringBuilder sb4 = new StringBuilder();
            SDUIGraphic graphic = card.getGraphic();
            if (graphic == null || (mark = graphic.getMark()) == null) {
                SDUIGraphic graphic2 = card.getGraphic();
                if (graphic2 != null && (icon = graphic2.getIcon()) != null) {
                    sb4.append(icon.getDescription());
                    sb4.append(TypeaheadConstants.DOT_VALUE);
                }
            } else {
                sb4.append(mark.getDescription());
                sb4.append(TypeaheadConstants.DOT_VALUE);
            }
            sb4.append(card.getPrimary());
            if (!card.getSecondaries().isEmpty()) {
                sb4.append(TypeaheadConstants.DOT_VALUE);
            }
            sb4.append(AccessibilityExtensionsKt.toContentDescription$default(card.getSecondaries(), null, 1, null));
            string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = card.getContentDescription();
            Intrinsics.m123812g(string);
        }
        return isClickable ? this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", StringsKt.m130283G0(string, TypeaheadConstants.DOT_VALUE)).format().toString() : string;
    }

    private final EnumC59868b toEGDSSpotlightTheme(SDUISpotlight sDUISpotlight) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[sDUISpotlight.ordinal()];
        if (i14 == 1) {
            return EnumC59868b.f237984f;
        }
        if (i14 == 2) {
            return EnumC59868b.f237986h;
        }
        if (i14 == 3) {
            return EnumC59868b.f237987i;
        }
        if (i14 != 4) {
            return null;
        }
        return EnumC59868b.f237985g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.expedia.bookings.data.DrawableResource$ResIdHolder] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v19, types: [com.expedia.bookings.data.DrawableResource] */
    /* JADX WARN: Type inference failed for: r8v20 */
    @Override // com.expedia.bookings.sdui.factory.TripsSlimCardFactory
    @NotNull
    public AbstractC36062d.SlimCard create(@NotNull SDUISlimCard slimCard) {
        EnumC59868b eGDSSpotlightTheme;
        DrawableResource drawableResourceCreate;
        String strE0;
        ?? urlHolder;
        SDUIUri.Http url;
        SDUIIllustration illustration;
        SDUIIllustration illustration2;
        SDUIIcon icon;
        SDUIIcon icon2;
        Intrinsics.checkNotNullParameter(slimCard, "slimCard");
        boolean z14 = slimCard.getAction() != null;
        SDUIGraphic graphic = slimCard.getGraphic();
        if (((graphic == null || (icon2 = graphic.getIcon()) == null) ? null : icon2.getSpotLight()) != null) {
            SDUIGraphic graphic2 = slimCard.getGraphic();
            SDUISpotlight spotLight = (graphic2 == null || (icon = graphic2.getIcon()) == null) ? null : icon.getSpotLight();
            Intrinsics.m123812g(spotLight);
            eGDSSpotlightTheme = toEGDSSpotlightTheme(spotLight);
        } else {
            eGDSSpotlightTheme = null;
        }
        SDUIGraphic graphic3 = slimCard.getGraphic();
        if ((graphic3 != null ? graphic3.getIllustration() : null) != null) {
            SDUIGraphic graphic4 = slimCard.getGraphic();
            String url2 = (graphic4 == null || (illustration2 = graphic4.getIllustration()) == null) ? null : illustration2.getUrl();
            String str = url2 == null ? "" : url2;
            SDUIGraphic graphic5 = slimCard.getGraphic();
            drawableResourceCreate = new DrawableResource.UrlHolder(str, (graphic5 == null || (illustration = graphic5.getIllustration()) == null) ? null : illustration.getDescription(), false, 4, null);
        } else {
            SDUIGraphic graphic6 = slimCard.getGraphic();
            drawableResourceCreate = graphic6 != null ? this.graphicFactory.create(graphic6) : null;
        }
        Integer numValueOf = drawableResourceCreate instanceof DrawableResource.ResIdHolder ? Integer.valueOf(((DrawableResource.ResIdHolder) drawableResourceCreate).getId()) : null;
        EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = (eGDSSpotlightTheme == null || numValueOf == null) ? null : new EGDSIconSpotlightAttributes(numValueOf.intValue(), true, null, eGDSSpotlightTheme, 4, null);
        String primary = slimCard.getPrimary();
        String strE02 = CollectionsKt.m123302E0(slimCard.getSecondaries(), "\n", null, null, 0, null, null, 62, null);
        if (slimCard.getSubtexts().isEmpty()) {
            strE0 = null;
        } else {
            List<SDUISlimCardSubText> subtexts = slimCard.getSubtexts();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(subtexts, 10));
            Iterator it = subtexts.iterator();
            while (it.hasNext()) {
                arrayList.add(((SDUISlimCardSubText) it.next()).getHeader());
            }
            strE0 = CollectionsKt.m123302E0(arrayList, "\n", null, null, 0, null, null, 62, null);
        }
        SDUISlimCardSubText sDUISlimCardSubText = (SDUISlimCardSubText) CollectionsKt.firstOrNull(slimCard.getSubtexts());
        if ((sDUISlimCardSubText != null ? sDUISlimCardSubText.getIcon() : null) == null) {
            SDUISlimCardSubText sDUISlimCardSubText2 = (SDUISlimCardSubText) CollectionsKt.firstOrNull(slimCard.getSubtexts());
            if ((sDUISlimCardSubText2 != null ? sDUISlimCardSubText2.getMark() : null) != null) {
                SDUISlimCardSubText sDUISlimCardSubText3 = (SDUISlimCardSubText) CollectionsKt.firstOrNull(slimCard.getSubtexts());
                SDUIMark mark = sDUISlimCardSubText3 != null ? sDUISlimCardSubText3.getMark() : null;
                ResourceFinder resourceFinder = this.resourceFinder;
                String token = mark != null ? mark.getToken() : null;
                if (token == null) {
                    token = "";
                }
                Integer drawableResId = resourceFinder.getDrawableResId(token);
                if (drawableResId != null) {
                    urlHolder = new DrawableResource.ResIdHolder(drawableResId.intValue(), mark != null ? mark.getDescription() : null, true);
                } else {
                    String value = (mark == null || (url = mark.getUrl()) == null) ? null : url.getValue();
                    urlHolder = new DrawableResource.UrlHolder(value == null ? "" : value, mark != null ? mark.getDescription() : null, false, 4, null);
                }
            }
            return new AbstractC36062d.SlimCard(new TripsSlimCardViewModel(primary, strE02, strE0, urlHolder, drawableResourceCreate, slimCard.getImpressionAnalytics(), getContentDescription(slimCard, z14), z14, eGDSIconSpotlightAttributes, this.clickListenerFactory.create(slimCard.getAction())));
        }
        SDUISlimCardSubText sDUISlimCardSubText4 = (SDUISlimCardSubText) CollectionsKt.firstOrNull(slimCard.getSubtexts());
        SDUIIcon icon3 = sDUISlimCardSubText4 != null ? sDUISlimCardSubText4.getIcon() : null;
        ResourceFinder resourceFinder2 = this.resourceFinder;
        String id4 = icon3 != null ? icon3.getId() : null;
        Integer drawableResId2 = resourceFinder2.getDrawableResId(id4 != null ? id4 : "");
        if (drawableResId2 != null) {
            resIdHolder = new DrawableResource.ResIdHolder(drawableResId2.intValue(), icon3 != null ? icon3.getDescription() : null, true);
        }
        urlHolder = resIdHolder;
        return new AbstractC36062d.SlimCard(new TripsSlimCardViewModel(primary, strE02, strE0, urlHolder, drawableResourceCreate, slimCard.getImpressionAnalytics(), getContentDescription(slimCard, z14), z14, eGDSIconSpotlightAttributes, this.clickListenerFactory.create(slimCard.getAction())));
    }
}
