package com.egcomponents.image;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.Registry;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53667i;
import n33.C53668j;
import org.jetbrains.annotations.NotNull;
import re0.AbstractC65304a;
import ze0.C87149g;

/* compiled from: SvgModule.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/egcomponents/image/SvgModule;", "Lre0/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/bumptech/glide/b;", "glide", "Lcom/bumptech/glide/Registry;", "registry", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Lcom/bumptech/glide/b;Lcom/bumptech/glide/Registry;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SvgModule extends AbstractC65304a {
    @Override // re0.AbstractC65306c
    /* renamed from: a */
    public void mo35134a(@NotNull Context context, @NotNull ComponentCallbacks2C8780b glide, @NotNull Registry registry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(glide, "glide");
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.m35153q(C87149g.class, PictureDrawable.class, new C53668j()).m35139c(InputStream.class, C87149g.class, new C53667i());
    }
}
