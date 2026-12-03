package vn.rikkei.helpdesk.ticket;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AssignTicketRequest(
        @NotBlank(message = "assignee là bắt buộc")
        @Email(message = "Email không hợp lệ")
        @Size(max = 150, message = "assignee tối đa 150 ký tự")
        String assignee) {
}
