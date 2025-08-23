package androidx.view;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ViewModelStore.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0003R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroidx/lifecycle/h1;", "", "<init>", "()V", "", Element.JSON_PROPERTY_KEY, "Landroidx/lifecycle/d1;", "viewModel", "", "d", "(Ljava/lang/String;Landroidx/lifecycle/d1;)V", "b", "(Ljava/lang/String;)Landroidx/lifecycle/d1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "Ljava/util/Map;", "map", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.h1 */
/* loaded from: classes.dex */
public class C4098h1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, AbstractC4086d1> map = new LinkedHashMap();

    /* renamed from: a */
    public final void m18703a() {
        Iterator<AbstractC4086d1> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear$lifecycle_viewmodel_release();
        }
        this.map.clear();
    }

    /* renamed from: b */
    public final AbstractC4086d1 m18704b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.map.get(key);
    }

    @NotNull
    /* renamed from: c */
    public final Set<String> m18705c() {
        return new HashSet(this.map.keySet());
    }

    /* renamed from: d */
    public final void m18706d(@NotNull String key, @NotNull AbstractC4086d1 viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        AbstractC4086d1 abstractC4086d1Put = this.map.put(key, viewModel);
        if (abstractC4086d1Put != null) {
            abstractC4086d1Put.clear$lifecycle_viewmodel_release();
        }
    }
}
