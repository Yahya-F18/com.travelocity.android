package p308i3;

import android.os.PersistableBundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistableBundle.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "", "", "Landroid/os/PersistableBundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Landroid/os/PersistableBundle;", "core-ktx_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i3.o */
/* loaded from: classes.dex */
public final class C33557o {
    @NotNull
    /* renamed from: a */
    public static final PersistableBundle m99681a(@NotNull Map<String, ? extends Object> map) {
        PersistableBundle persistableBundleM99677a = C33555m.m99677a(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            C33555m.m99678b(persistableBundleM99677a, entry.getKey(), entry.getValue());
        }
        return persistableBundleM99677a;
    }
}
