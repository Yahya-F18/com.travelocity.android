package ar1;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomPlacePersistence.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lar1/b;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "places", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V", "b", "()Ljava/util/List;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/google/gson/e;", "Lcom/google/gson/e;", "gson", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/content/SharedPreferences;", "sharedPreferences", "d", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ar1.b */
/* loaded from: classes18.dex */
public final class C5116b {

    /* renamed from: e */
    public static final int f27772e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C19427e gson;

    /* renamed from: c, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences;

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ar1.b$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(((Companion.IndexedPlace) t14).getIndex()), Integer.valueOf(((Companion.IndexedPlace) t15).getIndex()));
        }
    }

    public C5116b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.gson = new C19427e();
        this.sharedPreferences = context.getSharedPreferences("custom_places_shared_pref", 0);
    }

    /* renamed from: a */
    public final void m24106a(@NotNull List<SuggestionV4> places) {
        Intrinsics.checkNotNullParameter(places, "places");
        SharedPreferences sharedPreferences = this.sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        List<SuggestionV4> list = places;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(this.gson.m53917x(new Companion.IndexedPlace(i14, (SuggestionV4) obj)));
            i14 = i15;
        }
        editorEdit.putStringSet("custom_places", CollectionsKt.m123362v1(arrayList));
        editorEdit.apply();
    }

    @NotNull
    /* renamed from: b */
    public final List<SuggestionV4> m24107b() {
        try {
            Set<String> stringSet = this.sharedPreferences.getStringSet("custom_places", C41081x.m123629e());
            if (stringSet != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = stringSet.iterator();
                while (it.hasNext()) {
                    Companion.IndexedPlace indexedPlace = (Companion.IndexedPlace) new C19427e().m53906l((String) it.next(), Companion.IndexedPlace.class);
                    if (indexedPlace != null) {
                        arrayList.add(indexedPlace);
                    }
                }
                List listF1 = CollectionsKt.m123330f1(arrayList, new b());
                if (listF1 != null) {
                    List list = listF1;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList2.add(((Companion.IndexedPlace) it4.next()).getPlace());
                    }
                    return arrayList2;
                }
            }
            return C41063f.m123527n();
        } catch (JsonSyntaxException unused) {
            return C41063f.m123527n();
        } catch (ClassCastException unused2) {
            return C41063f.m123527n();
        }
    }
}
