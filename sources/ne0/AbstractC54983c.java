package ne0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24626q;
import ee0.InterfaceC24630u;
import xe0.C82587k;

/* compiled from: DrawableResource.java */
/* renamed from: ne0.c */
/* loaded from: classes17.dex */
public abstract class AbstractC54983c<T extends Drawable> implements InterfaceC24630u<T>, InterfaceC24626q {

    /* renamed from: d */
    public final T f217523d;

    public AbstractC54983c(T t14) {
        this.f217523d = (T) C82587k.m260876d(t14);
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f217523d.getConstantState();
        return constantState == null ? this.f217523d : (T) constantState.newDrawable();
    }

    @Override // ee0.InterfaceC24626q
    public void initialize() {
        T t14 = this.f217523d;
        if (t14 instanceof BitmapDrawable) {
            ((BitmapDrawable) t14).getBitmap().prepareToDraw();
        } else if (t14 instanceof GifDrawable) {
            ((GifDrawable) t14).m35333e().prepareToDraw();
        }
    }
}
