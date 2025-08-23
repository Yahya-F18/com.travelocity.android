package zj0;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.p385io.TextStreamsKt;
import kotlin.text.Charsets;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TemplateJSONParser.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00020\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lzj0/c;", "Lzj0/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "templateFile", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "wrappedContext", "template_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zj0.c */
/* loaded from: classes17.dex */
public final class C87884c implements InterfaceC87883b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<Context> wrappedContext;

    public C87884c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.wrappedContext = new WeakReference<>(context);
    }

    @Override // zj0.InterfaceC87883b
    /* renamed from: a */
    public String mo276436a(int templateFile) {
        Resources resources;
        InputStream inputStreamOpenRawResource;
        Context context = this.wrappedContext.get();
        if (context == null || (resources = context.getResources()) == null || (inputStreamOpenRawResource = resources.openRawResource(templateFile)) == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), Segment.SIZE);
        try {
            String strM123725f = TextStreamsKt.m123725f(bufferedReader);
            CloseableKt.m123703a(bufferedReader, null);
            return strM123725f;
        } finally {
        }
    }
}
