package p607t1;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.collection.C1750e0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Resources.android.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lt1/g;", "", "<init>", "()V", "Landroid/content/res/Resources;", "res", "", "id", "Landroid/util/TypedValue;", "b", "(Landroid/content/res/Resources;I)Landroid/util/TypedValue;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/e0;", "Landroidx/collection/e0;", "resIdPathMap", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: t1.g */
/* loaded from: classes.dex */
public final class C71328g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1750e0<TypedValue> resIdPathMap = new C1750e0<>(0, 1, null);

    /* renamed from: a */
    public final void m223053a() {
        synchronized (this) {
            this.resIdPathMap.m6039i();
            Unit unit = Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: b */
    public final TypedValue m223054b(@NotNull Resources res, int id4) {
        TypedValue typedValueM6180c;
        synchronized (this) {
            typedValueM6180c = this.resIdPathMap.m6180c(id4);
            if (typedValueM6180c == null) {
                typedValueM6180c = new TypedValue();
                res.getValue(id4, typedValueM6180c, true);
                this.resIdPathMap.m6046p(id4, typedValueM6180c);
            }
        }
        return typedValueM6180c;
    }
}
