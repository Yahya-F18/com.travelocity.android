package com.expedia.bookings.tracking;

import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.p063eg.clickstream.Tracker;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n01.FormLinkSelected;
import org.jetbrains.annotations.NotNull;
import u01.Event;
import u01.Experience;
import u01.Form;
import u01.FormPresented;

/* compiled from: ChatGptTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ChatGptTrackingImpl;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "clickstreamTracker", "Lcom/eg/clickstream/Tracker;", "<init>", "(Lcom/eg/clickstream/Tracker;)V", "trackChatGptHomeEntryShown", "", "trackEventChatGptHomeEntryTapped", "trackChatGptSignInShown", "trackChatGptDiscoverEntryShown", "trackEventChatGptDiscoverEntryTapped", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChatGptTrackingImpl implements ChatGptTracking {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickstreamTracker;

    public ChatGptTrackingImpl(@NotNull Tracker clickstreamTracker) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        this.clickstreamTracker = clickstreamTracker;
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking
    public void trackChatGptDiscoverEntryShown() {
        Event event = new Event(null, "chatGPT", null, null, "chatGPT.App.Discover.shown", 13, null);
        Experience experience = new Experience("Discover", "ChatGPT Discover Entry Card Shown");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new FormPresented(event, experience, new Form("chatGPT", string)), null, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking
    public void trackChatGptHomeEntryShown() {
        Event event = new Event(null, "chatGPT", null, null, "chatGPT.App.LaunchScreen.shown", 13, null);
        Experience experience = new Experience("App.LaunchScreen", "ChatGPT Home Entry Card Shown");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new FormPresented(event, experience, new Form("chatGPT", string)), null, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking
    public void trackChatGptSignInShown() {
        Event event = new Event(null, "chatGPT", null, null, "chatGPT.signIn.pageLoad", 13, null);
        Experience experience = new Experience("chatGPT.signIn", "ChatGPT SignIn Modal Shown");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new FormPresented(event, experience, new Form("chatGPT", string)), null, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking
    public void trackEventChatGptDiscoverEntryTapped() {
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new FormLinkSelected(new n01.Event(null, "chatGPT", null, null, "chatGPT.App.Discover.entry", 13, null), new n01.Experience("Discover", "ChatGPT Discover Entry Tapped")), null, 2, null);
    }

    @Override // com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking
    public void trackEventChatGptHomeEntryTapped() {
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new FormLinkSelected(new n01.Event(null, "chatGPT", null, null, "chatGPT.App.LaunchScreen.entry", 13, null), new n01.Experience("App.LaunchScreen", "ChatGPT Home Entry Tapped")), null, 2, null);
    }
}
