package pe0;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24626q;
import ne0.AbstractC54983c;

/* compiled from: GifDrawableResource.java */
/* renamed from: pe0.d */
/* loaded from: classes17.dex */
public class C59959d extends AbstractC54983c<GifDrawable> implements InterfaceC24626q {
    public C59959d(GifDrawable gifDrawable) {
        super(gifDrawable);
    }

    @Override // ee0.InterfaceC24630u
    /* renamed from: a */
    public void mo72830a() {
        ((GifDrawable) this.f217523d).stop();
        ((GifDrawable) this.f217523d).m35339k();
    }

    @Override // ee0.InterfaceC24630u
    @NonNull
    /* renamed from: b */
    public Class<GifDrawable> mo72831b() {
        return GifDrawable.class;
    }

    @Override // ee0.InterfaceC24630u
    public int getSize() {
        return ((GifDrawable) this.f217523d).m35337i();
    }

    @Override // ne0.AbstractC54983c, ee0.InterfaceC24626q
    public void initialize() {
        ((GifDrawable) this.f217523d).m35333e().prepareToDraw();
    }
}
