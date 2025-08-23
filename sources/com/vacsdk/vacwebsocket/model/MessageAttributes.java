package com.vacsdk.vacwebsocket.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageAttributes;", "", "skillUri", "", "disableSendMessage", "objectiveId", "taskName", "disable_send_message", "dialogueState", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDialogueState", "()Ljava/lang/String;", "getDisableSendMessage", "getDisable_send_message", "getObjectiveId", "getSkillUri", "getTaskName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class MessageAttributes {

    @NotNull
    private final String dialogueState;

    @NotNull
    private final String disableSendMessage;

    @NotNull
    private final String disable_send_message;

    @NotNull
    private final String objectiveId;

    @NotNull
    private final String skillUri;

    @NotNull
    private final String taskName;

    public MessageAttributes(@NotNull String skillUri, @NotNull String disableSendMessage, @NotNull String objectiveId, @NotNull String taskName, @NotNull String disable_send_message, @NotNull String dialogueState) {
        Intrinsics.checkNotNullParameter(skillUri, "skillUri");
        Intrinsics.checkNotNullParameter(disableSendMessage, "disableSendMessage");
        Intrinsics.checkNotNullParameter(objectiveId, "objectiveId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(disable_send_message, "disable_send_message");
        Intrinsics.checkNotNullParameter(dialogueState, "dialogueState");
        this.skillUri = skillUri;
        this.disableSendMessage = disableSendMessage;
        this.objectiveId = objectiveId;
        this.taskName = taskName;
        this.disable_send_message = disable_send_message;
        this.dialogueState = dialogueState;
    }

    public static /* synthetic */ MessageAttributes copy$default(MessageAttributes messageAttributes, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messageAttributes.skillUri;
        }
        if ((i14 & 2) != 0) {
            str2 = messageAttributes.disableSendMessage;
        }
        if ((i14 & 4) != 0) {
            str3 = messageAttributes.objectiveId;
        }
        if ((i14 & 8) != 0) {
            str4 = messageAttributes.taskName;
        }
        if ((i14 & 16) != 0) {
            str5 = messageAttributes.disable_send_message;
        }
        if ((i14 & 32) != 0) {
            str6 = messageAttributes.dialogueState;
        }
        String str7 = str5;
        String str8 = str6;
        return messageAttributes.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSkillUri() {
        return this.skillUri;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDisableSendMessage() {
        return this.disableSendMessage;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getObjectiveId() {
        return this.objectiveId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTaskName() {
        return this.taskName;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getDisable_send_message() {
        return this.disable_send_message;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getDialogueState() {
        return this.dialogueState;
    }

    @NotNull
    public final MessageAttributes copy(@NotNull String skillUri, @NotNull String disableSendMessage, @NotNull String objectiveId, @NotNull String taskName, @NotNull String disable_send_message, @NotNull String dialogueState) {
        Intrinsics.checkNotNullParameter(skillUri, "skillUri");
        Intrinsics.checkNotNullParameter(disableSendMessage, "disableSendMessage");
        Intrinsics.checkNotNullParameter(objectiveId, "objectiveId");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(disable_send_message, "disable_send_message");
        Intrinsics.checkNotNullParameter(dialogueState, "dialogueState");
        return new MessageAttributes(skillUri, disableSendMessage, objectiveId, taskName, disable_send_message, dialogueState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageAttributes)) {
            return false;
        }
        MessageAttributes messageAttributes = (MessageAttributes) other;
        return Intrinsics.m123810e(this.skillUri, messageAttributes.skillUri) && Intrinsics.m123810e(this.disableSendMessage, messageAttributes.disableSendMessage) && Intrinsics.m123810e(this.objectiveId, messageAttributes.objectiveId) && Intrinsics.m123810e(this.taskName, messageAttributes.taskName) && Intrinsics.m123810e(this.disable_send_message, messageAttributes.disable_send_message) && Intrinsics.m123810e(this.dialogueState, messageAttributes.dialogueState);
    }

    @NotNull
    public final String getDialogueState() {
        return this.dialogueState;
    }

    @NotNull
    public final String getDisableSendMessage() {
        return this.disableSendMessage;
    }

    @NotNull
    public final String getDisable_send_message() {
        return this.disable_send_message;
    }

    @NotNull
    public final String getObjectiveId() {
        return this.objectiveId;
    }

    @NotNull
    public final String getSkillUri() {
        return this.skillUri;
    }

    @NotNull
    public final String getTaskName() {
        return this.taskName;
    }

    public int hashCode() {
        return (((((((((this.skillUri.hashCode() * 31) + this.disableSendMessage.hashCode()) * 31) + this.objectiveId.hashCode()) * 31) + this.taskName.hashCode()) * 31) + this.disable_send_message.hashCode()) * 31) + this.dialogueState.hashCode();
    }

    @NotNull
    public String toString() {
        return "MessageAttributes(skillUri=" + this.skillUri + ", disableSendMessage=" + this.disableSendMessage + ", objectiveId=" + this.objectiveId + ", taskName=" + this.taskName + ", disable_send_message=" + this.disable_send_message + ", dialogueState=" + this.dialogueState + ')';
    }
}
