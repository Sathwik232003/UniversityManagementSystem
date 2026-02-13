package org.university.service;

import org.university.dto.AttendenceCreateRequest;
import org.university.entity.Attendance;

public interface AttendenceService {
	Attendance createAttendance(AttendenceCreateRequest req);

}
