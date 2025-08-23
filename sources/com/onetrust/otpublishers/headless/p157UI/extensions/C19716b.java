package com.onetrust.otpublishers.headless.p157UI.extensions;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import ce0.EnumC8009a;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.load.engine.GlideException;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import te0.InterfaceC72487f;
import ue0.InterfaceC75551h;

@Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J;\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0010\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"com/onetrust/otpublishers/headless/UI/extensions/ImageViewKt$loadBackupLogo$backupRequestListener$1", "Lte0/f;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "Lue0/h;", "target", "", "isFirstResource", "b", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;Lue0/h;Z)Z", "resource", "Lce0/a;", "dataSource", "onResourceReady", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;Lue0/h;Lce0/a;Z)Z", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.extensions.b */
/* loaded from: classes11.dex */
public final class C19716b implements InterfaceC72487f<Drawable> {

    /* renamed from: a */
    public final /* synthetic */ String f65760a;

    /* renamed from: b */
    public final /* synthetic */ String f65761b;

    /* renamed from: c */
    public final /* synthetic */ ImageView f65762c;

    /* renamed from: d */
    public final /* synthetic */ int f65763d;

    public C19716b(String str, String str2, ImageView imageView, int i14) {
        this.f65760a = str;
        this.f65761b = str2;
        this.f65762c = imageView;
        this.f65763d = i14;
    }

    /* renamed from: c */
    public static final void m55789c(String navigatedFrom, String str, ImageView this_loadBackupLogo, int i14) {
        Intrinsics.checkNotNullParameter(navigatedFrom, "$navigatedFrom");
        Intrinsics.checkNotNullParameter(this_loadBackupLogo, "$this_loadBackupLogo");
        OTLogger.m55341a(3, "OneTrust", "Logo shown for " + navigatedFrom + " failed for url " + str);
        ComponentCallbacks2C8780b.m35163u(this_loadBackupLogo).m35226q(Integer.valueOf(i14)).m226571j().m35217z0(this_loadBackupLogo);
    }

    @Override // te0.InterfaceC72487f
    /* renamed from: a */
    public boolean mo55790a(Drawable drawable, Object obj, InterfaceC75551h<Drawable> interfaceC75551h, EnumC8009a enumC8009a, boolean z14) {
        OTLogger.m55341a(3, "OneTrust", "Logo shown for " + this.f65760a + " for url " + this.f65761b);
        return false;
    }

    @Override // te0.InterfaceC72487f
    /* renamed from: b */
    public boolean mo55791b(GlideException e14, Object model, InterfaceC75551h<Drawable> target, boolean isFirstResource) {
        Handler handler = new Handler(Looper.getMainLooper());
        final String str = this.f65760a;
        final String str2 = this.f65761b;
        final ImageView imageView = this.f65762c;
        final int i14 = this.f65763d;
        handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.extensions.a
            @Override // java.lang.Runnable
            public final void run() {
                C19716b.m55789c(str, str2, imageView, i14);
            }
        });
        return false;
    }
}
