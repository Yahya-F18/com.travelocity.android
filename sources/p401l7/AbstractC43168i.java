package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataSource.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Ll7/i;", "", "Key", "Value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.i */
/* loaded from: classes12.dex */
public abstract class AbstractC43168i<Key, Value> {

    /* compiled from: DataSource.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u0018*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\bJ\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\b\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Ll7/i$a;", "", "Value", "other", "", "equals", "(Ljava/lang/Object;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "data", "b", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "prevKey", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "nextKey", "", "I", "()I", "itemsBefore", "e", "itemsAfter", PhoneLaunchActivity.TAG, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.i$a */
    public static final class a<Value> {

        /* renamed from: a, reason: from kotlin metadata */
        @JvmField
        @NotNull
        public final List<Value> data;

        /* renamed from: b, reason: from kotlin metadata */
        public final Object prevKey;

        /* renamed from: c, reason: from kotlin metadata */
        public final Object nextKey;

        /* renamed from: d, reason: from kotlin metadata */
        public final int itemsBefore;

        /* renamed from: e, reason: from kotlin metadata */
        public final int itemsAfter;

        /* renamed from: a, reason: from getter */
        public final int getItemsAfter() {
            return this.itemsAfter;
        }

        /* renamed from: b, reason: from getter */
        public final int getItemsBefore() {
            return this.itemsBefore;
        }

        /* renamed from: c, reason: from getter */
        public final Object getNextKey() {
            return this.nextKey;
        }

        /* renamed from: d, reason: from getter */
        public final Object getPrevKey() {
            return this.prevKey;
        }

        public boolean equals(Object other) {
            if (other instanceof a) {
                a aVar = (a) other;
                if (Intrinsics.m123810e(this.data, aVar.data) && Intrinsics.m123810e(this.prevKey, aVar.prevKey) && Intrinsics.m123810e(this.nextKey, aVar.nextKey) && this.itemsBefore == aVar.itemsBefore && this.itemsAfter == aVar.itemsAfter) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: DataSource.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Ll7/i$b;", "", "K", "Ll7/w;", "type", Element.JSON_PROPERTY_KEY, "", "initialLoadSize", "", "placeholdersEnabled", "pageSize", "<init>", "(Ll7/w;Ljava/lang/Object;IZI)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll7/w;", "getType$paging_common", "()Ll7/w;", "b", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getInitialLoadSize", "()I", "d", "Z", "getPlaceholdersEnabled", "()Z", "e", "getPageSize", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.i$b */
    public static final class b<K> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC43196w type;

        /* renamed from: b, reason: from kotlin metadata */
        public final K key;

        /* renamed from: c, reason: from kotlin metadata */
        public final int initialLoadSize;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean placeholdersEnabled;

        /* renamed from: e, reason: from kotlin metadata */
        public final int pageSize;

        public b(@NotNull EnumC43196w type, K k14, int i14, boolean z14, int i15) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
            this.key = k14;
            this.initialLoadSize = i14;
            this.placeholdersEnabled = z14;
            this.pageSize = i15;
            if (type != EnumC43196w.REFRESH && k14 == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }
    }
}
