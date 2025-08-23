package lb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kb2.TripsInputItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFormProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Llb2/a;", "", "<init>", "()V", "", "id", "Lkb2/e1;", "input", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkb2/e1;)V", "b", "(Ljava/lang/String;)Lkb2/e1;", "", "Ljava/util/Map;", "formInputValues", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lb2.a */
/* loaded from: classes19.dex */
public final class C43386a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, TripsInputItem<?>> formInputValues = new LinkedHashMap();

    /* renamed from: a */
    public final void m136784a(@NotNull String id4, @NotNull TripsInputItem<?> input) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(input, "input");
        this.formInputValues.put(id4, input);
    }

    /* renamed from: b */
    public final TripsInputItem<?> m136785b(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return this.formInputValues.get(id4);
    }
}
