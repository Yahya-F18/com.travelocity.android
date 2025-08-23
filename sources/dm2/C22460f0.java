package dm2;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.FigureElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import dm2.C22460f0;
import io.ably.lib.util.AgentHeaderCreator;
import java.net.URI;
import java.util.Iterator;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import pd3.EnumC59952a;

/* compiled from: ProductGalleryYoutubeVideoPlayer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ai\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0016\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006!²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010 \u001a\u0004\u0018\u00010\u001f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "videoUrl", "Lpd3/a;", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "", "playWhenReady", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "onPlayerStateChange", "", "onPlayerError", "Landroid/view/View$OnTouchListener;", "onTouchListener", "i", "(Ljava/lang/String;Lpd3/a;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroid/view/View$OnTouchListener;Landroidx/compose/runtime/a;II)V", "", FigureElement.JSON_PROPERTY_RATIO, "videoId", "E", "(FLjava/lang/String;)Ljava/lang/String;", "youtubeUrl", "D", "(Ljava/lang/String;)Ljava/lang/String;", "errorCode", "C", "(I)Ljava/lang/String;", "isPlaying", "isPlayerReady", "initialPlay", "Landroid/webkit/WebView;", "webViewRef", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dm2.f0 */
/* loaded from: classes2.dex */
public final class C22460f0 {

    /* compiled from: ProductGalleryYoutubeVideoPlayer.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m122960d2 = {"dm2/f0$a", "", "", "onPlayerReady", "()V", "", "time", "onCurrentTime", "(F)V", "", "state", "onStateChange", "(I)V", "error", "onError", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dm2.f0$a */
    public static final class a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<Float> f77608a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<WebView> f77609b;

        /* renamed from: c */
        public final /* synthetic */ c f77610c;

        public a(InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<WebView> interfaceC53449i12, c cVar) {
            this.f77608a = interfaceC53449i1;
            this.f77609b = interfaceC53449i12;
            this.f77610c = cVar;
        }

        /* renamed from: b */
        public static final void m65632b(float f14, InterfaceC53449i1 interfaceC53449i1) {
            if (f14 > 0.0f) {
                String str = "seekToTime(" + f14 + ", true);";
                WebView webViewM65617m = C22460f0.m65617m(interfaceC53449i1);
                if (webViewM65617m != null) {
                    webViewM65617m.evaluateJavascript(str, null);
                }
            }
        }

        @JavascriptInterface
        public final void onCurrentTime(float time) {
            this.f77608a.setValue(Float.valueOf(time));
        }

        @JavascriptInterface
        public final void onError(int error) {
            this.f77610c.m65634b(error);
        }

        @JavascriptInterface
        public final void onPlayerReady() {
            final float fFloatValue = this.f77608a.getValue().floatValue();
            WebView webViewM65617m = C22460f0.m65617m(this.f77609b);
            if (webViewM65617m == null) {
                Log.e("Youtube", "WebView is null in onPlayerReady");
            } else {
                final InterfaceC53449i1<WebView> interfaceC53449i1 = this.f77609b;
                webViewM65617m.post(new Runnable() { // from class: dm2.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C22460f0.a.m65632b(fFloatValue, interfaceC53449i1);
                    }
                });
            }
        }

        @JavascriptInterface
        public final void onStateChange(int state) {
            this.f77610c.m65633a(state);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"dm2/f0$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dm2.f0$b */
    public static final class b implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1 f77611a;

        public b(InterfaceC53449i1 interfaceC53449i1) {
            this.f77611a = interfaceC53449i1;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            WebView webViewM65617m = C22460f0.m65617m(this.f77611a);
            if (webViewM65617m != null) {
                webViewM65617m.evaluateJavascript("getCurrentTime();", null);
            }
        }
    }

    /* compiled from: ProductGalleryYoutubeVideoPlayer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m122960d2 = {"dm2/f0$c", "", "", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "error", "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dm2.f0$c */
    public static final class c {

        /* renamed from: a */
        public final /* synthetic */ Function1<Boolean, Unit> f77612a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f77613b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f77614c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f77615d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f77616e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, Function1<? super Integer, Unit> function12) {
            this.f77612a = function1;
            this.f77613b = interfaceC53449i1;
            this.f77614c = interfaceC53449i12;
            this.f77615d = interfaceC53449i13;
            this.f77616e = function12;
        }

        /* renamed from: a */
        public void m65633a(int state) {
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f77615d;
            boolean zM65626v = false;
            if (state == -1) {
                C22460f0.m65615k(this.f77614c, true);
            } else if (state != 0) {
                if (state == 1) {
                    C22460f0.m65616l(this.f77613b, false);
                    zM65626v = true;
                } else if (state != 2) {
                    zM65626v = C22460f0.m65626v(interfaceC53449i1);
                }
            }
            C22460f0.m65627w(interfaceC53449i1, zM65626v);
            this.f77612a.invoke(Boolean.valueOf(C22460f0.m65626v(this.f77615d)));
        }

        /* renamed from: b */
        public void m65634b(int error) {
            this.f77616e.invoke(Integer.valueOf(error));
        }
    }

    @NotNull
    /* renamed from: C */
    public static final String m65602C(int i14) {
        if (i14 == 2) {
            return "Invalid parameter: The video ID might be malformed or contains characters that are not allowed.";
        }
        if (i14 == 5) {
            return "HTML5 Player Error: The content cannot be played in the HTML5 player.";
        }
        if (i14 == 150) {
            return "Embedding not allowed: The owner has restricted playback on embedded players.";
        }
        if (i14 == 100) {
            return "Video not found: The video may have been removed or set to private.";
        }
        if (i14 == 101) {
            return "Embedding not allowed: The owner has restricted playback on embedded players.";
        }
        return "Unknown error occurred with code " + i14 + TypeaheadConstants.DOT_VALUE;
    }

    /* renamed from: D */
    public static final String m65603D(@NotNull String youtubeUrl) {
        URI uri;
        String host;
        Object next;
        Intrinsics.checkNotNullParameter(youtubeUrl, "youtubeUrl");
        try {
            uri = new URI(youtubeUrl);
            host = uri.getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        } catch (Exception unused) {
        }
        if (StringsKt.m130301U(host, "youtu.be", false, 2, null)) {
            String path = uri.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            return StringsKt.m130322e1(path, AgentHeaderCreator.AGENT_DIVIDER, null, 2, null);
        }
        String host2 = uri.getHost();
        Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
        if (StringsKt.m130301U(host2, "youtube.com", false, 2, null)) {
            String path2 = uri.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            if (C41405k.m130413P(path2, "/embed/", false, 2, null)) {
                String path3 = uri.getPath();
                Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
                return StringsKt.m130322e1(path3, "/embed/", null, 2, null);
            }
        }
        String host3 = uri.getHost();
        Intrinsics.checkNotNullExpressionValue(host3, "getHost(...)");
        if (StringsKt.m130301U(host3, "youtube.com", false, 2, null)) {
            String path4 = uri.getPath();
            Intrinsics.checkNotNullExpressionValue(path4, "getPath(...)");
            if (C41405k.m130413P(path4, "/shorts/", false, 2, null)) {
                String path5 = uri.getPath();
                Intrinsics.checkNotNullExpressionValue(path5, "getPath(...)");
                return StringsKt.m130322e1(path5, "/shorts/", null, 2, null);
            }
        }
        String host4 = uri.getHost();
        Intrinsics.checkNotNullExpressionValue(host4, "getHost(...)");
        if (StringsKt.m130301U(host4, "youtube.com", false, 2, null) && uri.getQuery() != null) {
            String query = uri.getQuery();
            Intrinsics.checkNotNullExpressionValue(query, "getQuery(...)");
            Iterator it = StringsKt.split$default(query, new String[]{"&"}, false, 0, 6, null).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C41405k.m130413P((String) next, "v=", false, 2, null)) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return StringsKt.m130322e1(str, "v=", null, 2, null);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: E */
    public static final String m65604E(float f14, @NotNull String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return "\n<!DOCTYPE html>\n<html>\n  <head>\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no\">\n      <style type=\"text/css\">\n        body {\n          margin: 0;\n          padding: 0;\n          overflow-x: hidden;\n        }\n      </style>\n  </head>\n  <body>\n    <div id=\"player\"></div>\n    <script>\n      var tag = document.createElement('script');\n      tag.src = \"https://www.youtube.com/iframe_api\";\n      var firstScriptTag = document.getElementsByTagName('script')[0];\n      firstScriptTag.parentNode.insertBefore(tag, firstScriptTag);\n\n      var player;\n\n      function onYouTubeIframeAPIReady() {\n        var width = document.documentElement.clientWidth;\n        var desiredAspectRatio = " + f14 + ";  // Desired aspect ratio\n        var height = width / desiredAspectRatio;\n        document.getElementById('player').style.width = width + 'px';\n        document.getElementById('player').style.height = height + 'px';\n        player = new YT.Player('player', {\n          width: width,\n          height: height,\n          videoId: '" + videoId + "',\n          events: {\n            'onReady': onPlayerReadyInternal,\n            'onStateChange': onPlayerStateChange,\n            'onError': onPlayerError\n          },\n          playerVars: {\n            rel: 0,\n            showinfo: 0,\n            autoplay: 1,\n            controls: 1,\n            fs: 0\n          }\n        });\n      }\n\n      function onPlayerReadyInternal(event) {\n        console.log(\"JS: onPlayerReadyInternal called\");\n        try {\n          Android.onPlayerReady();\n        } catch (e) {\n          console.log(\"JS ERROR: Android.onPlayerReady() failed\", e);\n        }\n      }\n\n\n\n      function getCurrentTime() {\n        if (player && player.getCurrentTime) {\n          var time = player.getCurrentTime();\n          Android.onCurrentTime(time);\n        }\n      }\n\n      function seekToTime(seconds, shouldPlay) {\n        if (player && player.seekTo) {\n          player.pauseVideo();  // Ensure the video is paused before seeking\n          player.seekTo(seconds, true);\n          console.log(\"Seeking to: \", seconds, \"Autoplay:\", shouldPlay);\n          if (shouldPlay) {\n            player.playVideo();\n          }\n        }\n      }\n\n      function onPlayerStateChange(event) {\n        Android.onStateChange(event.data);\n      }\n      \n      function onPlayerError(event) {\n        Android.onError(event.data);\n      }\n      \n    </script>\n  </body>\n</html>\n";
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65613i(@org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final pd3.EnumC59952a r33, final boolean r34, androidx.compose.p019ui.Modifier r35, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r37, android.view.View.OnTouchListener r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 964
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dm2.C22460f0.m65613i(java.lang.String, pd3.a, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, android.view.View$OnTouchListener, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m65614j(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m65615k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final void m65616l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final WebView m65617m(InterfaceC53449i1<WebView> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: n */
    public static final void m65618n(InterfaceC53449i1<WebView> interfaceC53449i1, WebView webView) {
        interfaceC53449i1.setValue(webView);
    }

    /* renamed from: o */
    public static final InterfaceC53449i1 m65619o() {
        return C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null);
    }

    /* renamed from: p */
    public static final InterfaceC53418c0 m65620p(InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new b(interfaceC53449i1);
    }

    /* renamed from: q */
    public static final WebView m65621q(Context context, View.OnTouchListener onTouchListener, float f14, String str, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, c cVar, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(context);
        m65618n(interfaceC53449i1, webView);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.setOnTouchListener(onTouchListener);
        webView.setWebChromeClient(new WebChromeClient());
        webView.addJavascriptInterface(new a(interfaceC53449i12, interfaceC53449i1, cVar), "Android");
        webView.loadDataWithBaseURL(null, m65604E(f14, str), "text/html", "UTF-8", null);
        return webView;
    }

    /* renamed from: r */
    public static final Unit m65622r(InterfaceC53449i1 interfaceC53449i1, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Number) interfaceC53449i1.getValue()).floatValue() > 0.0f) {
            it.evaluateJavascript("seekToTime(" + interfaceC53449i1.getValue() + ", true);", null);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m65623s(String str, EnumC59952a enumC59952a, boolean z14, Modifier modifier, Function1 function1, Function1 function12, View.OnTouchListener onTouchListener, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65613i(str, enumC59952a, z14, modifier, function1, function12, onTouchListener, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m65624t(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m65625u(String str, EnumC59952a enumC59952a, boolean z14, Modifier modifier, Function1 function1, Function1 function12, View.OnTouchListener onTouchListener, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65613i(str, enumC59952a, z14, modifier, function1, function12, onTouchListener, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m65626v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m65627w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
