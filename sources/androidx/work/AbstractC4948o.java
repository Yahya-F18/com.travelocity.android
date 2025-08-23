package androidx.work;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputMergerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Landroidx/work/o;", "", "<init>", "()V", "", "className", "Landroidx/work/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Landroidx/work/n;", "b", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.o */
/* loaded from: classes12.dex */
public abstract class AbstractC4948o {
    /* renamed from: a */
    public abstract AbstractC4947n mo23586a(@NotNull String className);

    /* renamed from: b */
    public final AbstractC4947n m23587b(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        AbstractC4947n abstractC4947nMo23586a = mo23586a(className);
        return abstractC4947nMo23586a == null ? C4949p.m23588a(className) : abstractC4947nMo23586a;
    }
}
