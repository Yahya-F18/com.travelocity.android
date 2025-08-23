package kotlin;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.expedia.android.design.component.UDSImageMissingDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaceHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lc53/u;", "Lc53/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "create", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.u */
/* loaded from: classes3.dex */
public final class C7556u implements InterfaceC7555t {

    /* renamed from: a */
    @NotNull
    public static final C7556u f38876a = new C7556u();

    @Override // kotlin.InterfaceC7555t
    @NotNull
    public Drawable create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UDSImageMissingDrawable(context);
    }
}
