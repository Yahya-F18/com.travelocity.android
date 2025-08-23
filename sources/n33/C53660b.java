package n33;

import android.graphics.drawable.Drawable;
import ce0.EnumC8009a;
import com.bumptech.glide.load.engine.GlideException;
import com.expedia.bookings.utils.RequestListener;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import te0.InterfaceC72487f;
import ue0.InterfaceC75551h;

/* compiled from: DefaultGlideImageLoadListener.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ln33/b;", "Lte0/f;", "Landroid/graphics/drawable/Drawable;", "Lcom/expedia/bookings/utils/RequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/expedia/bookings/utils/RequestListener;)V", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lue0/h;", "target", "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lue0/h;Z)Z", "resource", "Lce0/a;", "dataSource", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lue0/h;Lce0/a;Z)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/utils/RequestListener;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n33.b */
/* loaded from: classes3.dex */
public final class C53660b implements InterfaceC72487f<Drawable> {

    /* renamed from: a, reason: from kotlin metadata */
    public final RequestListener listener;

    public C53660b(RequestListener requestListener) {
        this.listener = requestListener;
    }

    @Override // te0.InterfaceC72487f
    /* renamed from: b */
    public boolean mo55791b(GlideException e14, Object model, InterfaceC75551h<Drawable> target, boolean isFirstResource) {
        RequestListener requestListener = this.listener;
        if (requestListener != null) {
            return requestListener.onError();
        }
        return false;
    }

    @Override // te0.InterfaceC72487f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo55790a(Drawable resource, Object model, InterfaceC75551h<Drawable> target, EnumC8009a dataSource, boolean isFirstResource) {
        RequestListener requestListener = this.listener;
        if (requestListener != null) {
            return requestListener.onSuccess();
        }
        return false;
    }
}
