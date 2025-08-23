package sf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;
import sy.PropertyContentExpando;
import sy.PropertyContentExpandoButton;

/* compiled from: PropertyContentExpando.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a%\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, m122960d2 = {"Lsy/ue;", "Lkotlin/Pair;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/ue;)Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf2.a */
/* loaded from: classes19.dex */
public final class C68654a {
    @NotNull
    /* renamed from: a */
    public static final Pair<String, String> m214629a(PropertyContentExpando propertyContentExpando) {
        PropertyContentExpando.CollapseButton collapseButton;
        PropertyContentExpandoButton propertyContentExpandoButton;
        PropertyContentExpando.ExpandButton expandButton;
        PropertyContentExpandoButton propertyContentExpandoButton2;
        String accessibilityLabel = null;
        String accessibilityLabel2 = (propertyContentExpando == null || (expandButton = propertyContentExpando.getExpandButton()) == null || (propertyContentExpandoButton2 = expandButton.getPropertyContentExpandoButton()) == null) ? null : propertyContentExpandoButton2.getAccessibilityLabel();
        if (accessibilityLabel2 == null) {
            accessibilityLabel2 = "";
        }
        if (propertyContentExpando != null && (collapseButton = propertyContentExpando.getCollapseButton()) != null && (propertyContentExpandoButton = collapseButton.getPropertyContentExpandoButton()) != null) {
            accessibilityLabel = propertyContentExpandoButton.getAccessibilityLabel();
        }
        return TuplesKt.m122991a(accessibilityLabel2, accessibilityLabel != null ? accessibilityLabel : "");
    }

    @NotNull
    /* renamed from: b */
    public static final Pair<ClientSideAnalytics, ClientSideAnalytics> m214630b(PropertyContentExpando propertyContentExpando) {
        PropertyContentExpando.CollapseButton collapseButton;
        PropertyContentExpandoButton propertyContentExpandoButton;
        PropertyContentExpandoButton.Analytics analytics;
        PropertyContentExpando.ExpandButton expandButton;
        PropertyContentExpandoButton propertyContentExpandoButton2;
        PropertyContentExpandoButton.Analytics analytics2;
        ClientSideAnalytics clientSideAnalytics = null;
        ClientSideAnalytics clientSideAnalytics2 = (propertyContentExpando == null || (expandButton = propertyContentExpando.getExpandButton()) == null || (propertyContentExpandoButton2 = expandButton.getPropertyContentExpandoButton()) == null || (analytics2 = propertyContentExpandoButton2.getAnalytics()) == null) ? null : analytics2.getClientSideAnalytics();
        if (propertyContentExpando != null && (collapseButton = propertyContentExpando.getCollapseButton()) != null && (propertyContentExpandoButton = collapseButton.getPropertyContentExpandoButton()) != null && (analytics = propertyContentExpandoButton.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return TuplesKt.m122991a(clientSideAnalytics2, clientSideAnalytics);
    }

    @NotNull
    /* renamed from: c */
    public static final Pair<String, String> m214631c(PropertyContentExpando propertyContentExpando) {
        PropertyContentExpando.CollapseButton collapseButton;
        PropertyContentExpandoButton propertyContentExpandoButton;
        PropertyContentExpando.ExpandButton expandButton;
        PropertyContentExpandoButton propertyContentExpandoButton2;
        String text = null;
        String text2 = (propertyContentExpando == null || (expandButton = propertyContentExpando.getExpandButton()) == null || (propertyContentExpandoButton2 = expandButton.getPropertyContentExpandoButton()) == null) ? null : propertyContentExpandoButton2.getText();
        if (text2 == null) {
            text2 = "";
        }
        if (propertyContentExpando != null && (collapseButton = propertyContentExpando.getCollapseButton()) != null && (propertyContentExpandoButton = collapseButton.getPropertyContentExpandoButton()) != null) {
            text = propertyContentExpandoButton.getText();
        }
        return TuplesKt.m122991a(text2, text != null ? text : "");
    }
}
