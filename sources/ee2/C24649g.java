package ee2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p252fx.PreBundledPackageSearchEntryCardQuery;
import p301hx.PackageUIButton;
import p301hx.PackageUIFloatingButton;

/* compiled from: PBBundledEntryCardVOFactory.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0010*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\r*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\r*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lee2/g;", "", "<init>", "()V", "Lfx/a$c;", "data", "Lee2/f;", "d", "(Lfx/a$c;)Lee2/f;", "", "imageArraySize", "Lfx/a$g;", "resp", "Lee2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILfx/a$g;)Lee2/b;", "Lee2/d;", "b", "(ILfx/a$g;)Lee2/d;", "Lfx/a$e;", "Lee2/c;", "j", "(Lfx/a$e;)Lee2/c;", "Lhx/a$d;", "h", "(Lhx/a$d;)Lee2/d;", "Lhx/j;", "i", "(Lhx/j;)Lee2/d;", "Lhx/a$a;", "e", "(Lhx/a$a;)Lee2/b;", "Lhx/j$a;", PhoneLaunchActivity.TAG, "(Lhx/j$a;)Lee2/b;", "Lke/s3;", "g", "(Lke/s3;)Lee2/c;", "Lke/l;", "clientSideAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lke/l;)Lee2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ee2.g */
/* loaded from: classes19.dex */
public final class C24649g {

    /* renamed from: a */
    @NotNull
    public static final C24649g f88002a = new C24649g();

    /* renamed from: a */
    public final PBBundledEntryCardAction m72874a(int imageArraySize, PreBundledPackageSearchEntryCardQuery.PreBundledPackageSearchEntryCard resp) {
        PackageUIButton.Action action;
        PackageUIFloatingButton.Action action2;
        if (imageArraySize == 4) {
            PackageUIFloatingButton packageUIFloatingButton = resp.getAction().getPackageUIFloatingButton();
            if (packageUIFloatingButton == null || (action2 = packageUIFloatingButton.getAction()) == null) {
                return null;
            }
            return m72879f(action2);
        }
        PackageUIButton packageUIButton = resp.getAction().getPackageUIButton();
        if (packageUIButton == null || (action = packageUIButton.getAction()) == null) {
            return null;
        }
        return m72878e(action);
    }

    /* renamed from: b */
    public final PBBundledEntryCardButton m72875b(int imageArraySize, PreBundledPackageSearchEntryCardQuery.PreBundledPackageSearchEntryCard resp) {
        PackageUIButton.Button button;
        if (imageArraySize == 4) {
            PackageUIFloatingButton packageUIFloatingButton = resp.getAction().getPackageUIFloatingButton();
            if (packageUIFloatingButton != null) {
                return m72882i(packageUIFloatingButton);
            }
            return null;
        }
        PackageUIButton packageUIButton = resp.getAction().getPackageUIButton();
        if (packageUIButton == null || (button = packageUIButton.getButton()) == null) {
            return null;
        }
        return m72881h(button);
    }

    /* renamed from: c */
    public final PBBundledEntryCardAnalytics m72876c(ClientSideAnalytics clientSideAnalytics) {
        return new PBBundledEntryCardAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId());
    }

    /* renamed from: d */
    public final PBBundledEntryCardVO m72877d(@NotNull PreBundledPackageSearchEntryCardQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PreBundledPackageSearchEntryCardQuery.PreBundledPackageSearchEntryCard preBundledPackageSearchEntryCard = data.getPreBundledPackageSearchEntryCard();
        if (preBundledPackageSearchEntryCard == null) {
            return null;
        }
        String heading = preBundledPackageSearchEntryCard.getHeading();
        List<PreBundledPackageSearchEntryCardQuery.SubHeading> listM84836e = preBundledPackageSearchEntryCard.m84836e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM84836e, 10));
        Iterator<T> it = listM84836e.iterator();
        while (it.hasNext()) {
            PreBundledPackageSearchEntryCardQuery.OnEGDSPlainText onEGDSPlainText = ((PreBundledPackageSearchEntryCardQuery.SubHeading) it.next()).getOnEGDSPlainText();
            String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(text);
        }
        List listQ1 = CollectionsKt.m123352q1(arrayList);
        List<PreBundledPackageSearchEntryCardQuery.Image> listM84834c = preBundledPackageSearchEntryCard.m84834c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM84834c, 10));
        for (PreBundledPackageSearchEntryCardQuery.Image image : listM84834c) {
            arrayList2.add(new PBBundledEntryCardImages(image.getUrl(), image.getDescription()));
        }
        List listQ12 = CollectionsKt.m123352q1(arrayList2);
        C24649g c24649g = f88002a;
        return new PBBundledEntryCardVO(heading, listQ1, listQ12, c24649g.m72875b(preBundledPackageSearchEntryCard.m84834c().size(), preBundledPackageSearchEntryCard), c24649g.m72874a(preBundledPackageSearchEntryCard.m84834c().size(), preBundledPackageSearchEntryCard), c24649g.m72883j(preBundledPackageSearchEntryCard.getImpressionAnalytics()));
    }

    /* renamed from: e */
    public final PBBundledEntryCardAction m72878e(PackageUIButton.Action action) {
        UiLinkAction.Resource resource;
        PackageUIButton.OnUILinkAction onUILinkAction = action.getOnUILinkAction();
        UiLinkAction uiLinkAction = onUILinkAction != null ? onUILinkAction.getUiLinkAction() : null;
        Uri uri = (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null) ? null : resource.getUri();
        HttpURI httpURI = uri != null ? uri.getHttpURI() : null;
        String value = uri != null ? uri.getValue() : null;
        if (value == null) {
            value = "";
        }
        String relativePath = httpURI != null ? httpURI.getRelativePath() : null;
        return new PBBundledEntryCardAction(value, relativePath != null ? relativePath : "", uiLinkAction != null ? m72880g(uiLinkAction) : null);
    }

    /* renamed from: f */
    public final PBBundledEntryCardAction m72879f(PackageUIFloatingButton.Action action) {
        UiLinkAction.Resource resource;
        UiLinkAction uiLinkAction = action.getUiLinkAction();
        Uri uri = (uiLinkAction == null || (resource = uiLinkAction.getResource()) == null) ? null : resource.getUri();
        HttpURI httpURI = uri != null ? uri.getHttpURI() : null;
        String value = uri != null ? uri.getValue() : null;
        if (value == null) {
            value = "";
        }
        String relativePath = httpURI != null ? httpURI.getRelativePath() : null;
        return new PBBundledEntryCardAction(value, relativePath != null ? relativePath : "", uiLinkAction != null ? m72880g(uiLinkAction) : null);
    }

    /* renamed from: g */
    public final PBBundledEntryCardAnalytics m72880g(UiLinkAction uiLinkAction) {
        return m72876c(uiLinkAction.getAnalytics().getClientSideAnalytics());
    }

    /* renamed from: h */
    public final PBBundledEntryCardButton m72881h(PackageUIButton.Button button) {
        String primary = button.getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new PBBundledEntryCardButton(primary, null);
    }

    /* renamed from: i */
    public final PBBundledEntryCardButton m72882i(PackageUIFloatingButton packageUIFloatingButton) {
        String primary = packageUIFloatingButton.getPrimary();
        if (primary == null) {
            primary = "";
        }
        return new PBBundledEntryCardButton(primary, packageUIFloatingButton.getAccessibility());
    }

    /* renamed from: j */
    public final PBBundledEntryCardAnalytics m72883j(PreBundledPackageSearchEntryCardQuery.ImpressionAnalytics impressionAnalytics) {
        return m72876c(impressionAnalytics.getClientSideAnalytics());
    }
}
