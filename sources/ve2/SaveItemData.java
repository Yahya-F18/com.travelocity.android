package ve2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardMediaSection;
import p497oy.LodgingSaveItem;

/* compiled from: LodgingShortlistingData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001\u0014B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lve2/c;", "", "", "initialChecked", "Lve2/d;", "labels", C20312i.f69494e, "", "", "itemsIds", "<init>", "(ZLve2/d;Lve2/d;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Lve2/d;", "getLabels", "()Lve2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/util/List;", "getItemsIds", "()Ljava/util/List;", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ve2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SaveItemData {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f317113f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean initialChecked;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SaveItemStrings labels;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final SaveItemStrings messages;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> itemsIds;

    /* compiled from: LodgingShortlistingData.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lve2/c$a;", "", "<init>", "()V", "Loy/x4$g;", "graphQlData", "", "", "cachedShortlist", "Lve2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/x4$g;Ljava/util/Set;)Lve2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ve2.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SaveItemData m243806a(@NotNull LodgingCardMediaSection.SaveItem graphQlData, @NotNull Set<String> cachedShortlist) {
            Intrinsics.checkNotNullParameter(graphQlData, "graphQlData");
            Intrinsics.checkNotNullParameter(cachedShortlist, "cachedShortlist");
            LodgingSaveItem lodgingSaveItem = graphQlData.getLodgingSaveItem();
            boolean zM243803b = C77722b.m243803b(cachedShortlist, lodgingSaveItem);
            LodgingSaveItem.Labels labels = lodgingSaveItem.getLabels();
            SaveItemStrings saveItemStrings = labels != null ? new SaveItemStrings(labels.getRemoveLabel(), labels.getSaveLabel()) : null;
            LodgingSaveItem.Messages messages = lodgingSaveItem.getMessages();
            SaveItemStrings saveItemStrings2 = messages != null ? new SaveItemStrings(messages.getRemoveMessage(), messages.getSaveMessage()) : null;
            List<LodgingSaveItem.Item> listM184183d = lodgingSaveItem.m184183d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM184183d, 10));
            Iterator<T> it = listM184183d.iterator();
            while (it.hasNext()) {
                arrayList.add(((LodgingSaveItem.Item) it.next()).getItemId());
            }
            return new SaveItemData(zM243803b, saveItemStrings, saveItemStrings2, arrayList);
        }

        public Companion() {
        }
    }

    public SaveItemData(boolean z14, SaveItemStrings saveItemStrings, SaveItemStrings saveItemStrings2, @NotNull List<String> itemsIds) {
        Intrinsics.checkNotNullParameter(itemsIds, "itemsIds");
        this.initialChecked = z14;
        this.labels = saveItemStrings;
        this.messages = saveItemStrings2;
        this.itemsIds = itemsIds;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getInitialChecked() {
        return this.initialChecked;
    }

    /* renamed from: b, reason: from getter */
    public final SaveItemStrings getMessages() {
        return this.messages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveItemData)) {
            return false;
        }
        SaveItemData saveItemData = (SaveItemData) other;
        return this.initialChecked == saveItemData.initialChecked && Intrinsics.m123810e(this.labels, saveItemData.labels) && Intrinsics.m123810e(this.messages, saveItemData.messages) && Intrinsics.m123810e(this.itemsIds, saveItemData.itemsIds);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.initialChecked) * 31;
        SaveItemStrings saveItemStrings = this.labels;
        int iHashCode2 = (iHashCode + (saveItemStrings == null ? 0 : saveItemStrings.hashCode())) * 31;
        SaveItemStrings saveItemStrings2 = this.messages;
        return ((iHashCode2 + (saveItemStrings2 != null ? saveItemStrings2.hashCode() : 0)) * 31) + this.itemsIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "SaveItemData(initialChecked=" + this.initialChecked + ", labels=" + this.labels + ", messages=" + this.messages + ", itemsIds=" + this.itemsIds + ")";
    }
}
