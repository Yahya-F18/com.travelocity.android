package oq1;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconText;
import ge.EgdsNestedLevelOneList;
import ge.EgdsStandardLink;
import ge.EgdsTextIconLinkListItem;
import ge.EgdsTextIconListItem;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.List;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.hn0;
import md0.uq4;
import md0.vm0;
import org.jetbrains.annotations.NotNull;
import s72.C68028d;
import uc3.EGDSListItem;

/* compiled from: EGDSListUtils.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lge/pa;", "listItem", "Landroid/content/Context;", "context", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/pa;Landroid/content/Context;)Ljava/util/List;", "Lge/u9;", "Lge/l4;", "b", "(Lge/u9;)Lge/l4;", "Lge/k9;", "Lge/x7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/k9;)Lge/x7;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oq1.c */
/* loaded from: classes18.dex */
public final class C58215c {
    @NotNull
    /* renamed from: a */
    public static final List<Object> m182115a(@NotNull EgdsTextStandardListItem listItem, @NotNull Context context) {
        EgdsNestedLevelOneList egdsNestedLevelOneList;
        Intrinsics.checkNotNullParameter(listItem, "listItem");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EGDSListItem(listItem.getText(), C68028d.m213497a(listItem.getStyle())));
        EgdsTextStandardListItem.NestedLevelOneList nestedLevelOneList = listItem.getNestedLevelOneList();
        if (nestedLevelOneList != null && (egdsNestedLevelOneList = nestedLevelOneList.getEgdsNestedLevelOneList()) != null && !egdsNestedLevelOneList.m88136a().isEmpty()) {
            arrayList.addAll(C58222j.m182131b(egdsNestedLevelOneList, context));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final EgdsIconText m182116b(@NotNull EgdsTextIconListItem egdsTextIconListItem) {
        Intrinsics.checkNotNullParameter(egdsTextIconListItem, "<this>");
        return new EgdsIconText(new EgdsIconText.Icon(egdsTextIconListItem.getIcon().get__typename(), egdsTextIconListItem.getIcon().getIcon()), egdsTextIconListItem.getText(), "EgdsIconText");
    }

    @NotNull
    /* renamed from: c */
    public static final EgdsStandardLink m182117c(@NotNull EgdsTextIconLinkListItem egdsTextIconLinkListItem) {
        Intrinsics.checkNotNullParameter(egdsTextIconLinkListItem, "<this>");
        return new EgdsStandardLink(egdsTextIconLinkListItem.getText(), false, hn0.f192392h, vm0.f204869g, new EgdsStandardLink.LinkIcon(egdsTextIconLinkListItem.getIcon().get__typename(), egdsTextIconLinkListItem.getIcon().getIcon()), new EgdsStandardLink.LinkAction("", new UiLinkAction(egdsTextIconLinkListItem.getAction().getAccessibility(), new UiLinkAction.Resource(egdsTextIconLinkListItem.getAction().getResource().get__typename(), egdsTextIconLinkListItem.getAction().getResource().getUri()), uq4.f202407h, new UiLinkAction.Analytics(egdsTextIconLinkListItem.getAction().getAnalytics().get__typename(), egdsTextIconLinkListItem.getAction().getAnalytics().getClientSideAnalytics()))));
    }
}
