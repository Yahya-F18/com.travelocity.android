package com.expedia.bookings.vac;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.expedia.bookings.activity.ChatBotWebViewActivity;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.Metadata;

/* compiled from: ChatBotWebViewChromeClient.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/vac/ChatBotWebViewChromeClient;", "Landroid/webkit/WebChromeClient;", "activity", "Lcom/expedia/bookings/activity/ChatBotWebViewActivity;", "<init>", "(Lcom/expedia/bookings/activity/ChatBotWebViewActivity;)V", "onShowFileChooser", "", CarsTestingTags.WEB_VIEW, "Landroid/webkit/WebView;", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChatBotWebViewChromeClient extends WebChromeClient {
    public static final int $stable = 8;
    private final ChatBotWebViewActivity activity;

    public ChatBotWebViewChromeClient(ChatBotWebViewActivity chatBotWebViewActivity) {
        this.activity = chatBotWebViewActivity;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ChatBotWebViewActivity chatBotWebViewActivity = this.activity;
        if (chatBotWebViewActivity != null) {
            chatBotWebViewActivity.setFilePathCallback(filePathCallback);
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"text/plain", "application/pdf", "image/jpeg", "image/png", "image/gif"});
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            intent.setType("*/*");
            this.activity.getFilePickerLauncher().m77483a(intent);
        }
        return true;
    }
}
