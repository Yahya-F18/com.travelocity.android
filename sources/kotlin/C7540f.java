package kotlin;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlaceHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lc53/f;", "Lc53/t;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "create", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "b", "Lc53/t;", "delegate", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.f */
/* loaded from: classes3.dex */
public final class C7540f implements InterfaceC7555t {

    /* renamed from: a */
    @NotNull
    public static final C7540f f38857a = new C7540f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC7555t delegate = C7556u.f38876a;

    /* renamed from: c */
    public static final int f38859c = 8;

    @Override // kotlin.InterfaceC7555t
    @NotNull
    public Drawable create(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return delegate.create(context);
    }
}
