package tj0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltj0/k;", "", "", "isValid", "", "", "validationMessages", "<init>", "(ZLjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.k */
/* loaded from: classes17.dex */
public final class C72655k {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean isValid;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> validationMessages;

    public C72655k(boolean z14, @NotNull List<String> validationMessages) {
        Intrinsics.checkNotNullParameter(validationMessages, "validationMessages");
        this.isValid = z14;
        this.validationMessages = validationMessages;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m228897a() {
        return this.validationMessages;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }
}
